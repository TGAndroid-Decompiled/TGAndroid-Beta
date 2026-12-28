package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class n9e extends TLMethod {
    public int id;
    public int limit;
    public String offset;
    public p5c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        hhd hhdVar;
        if (-1828487648 != i) {
            hhdVar = null;
        } else {
            hhdVar = new hhd();
        }
        return (hhd) TLObject.TLdeserialize("stats.publicForwards", hhdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stats.getStoryPublicForwards";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1505526026);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
