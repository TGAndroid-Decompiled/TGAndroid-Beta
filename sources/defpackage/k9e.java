package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class k9e extends TLMethod {
    public h2c channel;
    public int limit;
    public int msg_id;
    public String offset;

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
