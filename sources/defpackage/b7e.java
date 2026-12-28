package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class b7e extends TLMethod {
    public p5c peer;
    public ArrayList<f7c> stargift;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "payments.toggleStarGiftsPinnedToTop";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(353626032);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.stargift);
    }
}
