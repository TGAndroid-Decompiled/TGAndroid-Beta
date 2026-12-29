package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class hce extends TLMethod {
    public y4c channel;
    public int limit;
    public int msg_id;
    public String offset;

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
        return "stats.getMessagePublicForwards";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1595212100);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
