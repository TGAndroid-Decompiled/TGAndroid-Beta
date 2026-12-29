package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class amd extends TLObject {
    public ArrayList<Integer> dcs;
    public String token;

    @Override
    public final String getName() {
        return "wallet.secretPhraseParts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.token = inputSerializedData.readString(z);
        this.dcs = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-422514943);
        outputSerializedData.writeString(this.token);
        Vector.serializeInt(outputSerializedData, this.dcs);
    }
}
