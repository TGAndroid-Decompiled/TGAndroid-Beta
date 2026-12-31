package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ile extends TLMethod {
    public c0c channel;
    public int limit;
    public int msg_id;
    public String offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        usd usdVar;
        if (-1828487648 != i) {
            usdVar = null;
        } else {
            usdVar = new usd();
        }
        return (usd) TLObject.TLdeserialize("stats.publicForwards", usdVar, inputSerializedData, i, z);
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
