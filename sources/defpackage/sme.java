package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class sme extends TLMethod {
    public ArrayList<Integer> id = new ArrayList<>();
    public String message;
    public byte[] option;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return jrc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.report";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(433646405);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
        outputSerializedData.writeByteArray(this.option);
        outputSerializedData.writeString(this.message);
    }
}
