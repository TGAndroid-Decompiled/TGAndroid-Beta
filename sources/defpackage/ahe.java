package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ahe extends TLMethod {
    public h4c peer;
    public ArrayList<y5c> stargift;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return kxc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.createStarGiftCollection";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(524947079);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.stargift);
    }
}
