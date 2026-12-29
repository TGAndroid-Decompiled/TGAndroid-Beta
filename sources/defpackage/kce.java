package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class kce extends TLMethod {
    public int id;
    public int limit;
    public String offset;
    public g8c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        bkd bkdVar;
        if (-1828487648 != i) {
            bkdVar = null;
        } else {
            bkdVar = new bkd();
        }
        return (bkd) TLObject.TLdeserialize("stats.publicForwards", bkdVar, inputSerializedData, i, z);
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
