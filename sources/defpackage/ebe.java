package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ebe extends TLMethod {
    public h2c channel;
    public lub filter;
    private int flags;
    public boolean force;
    public int limit;
    public int pts;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        bid bidVar;
        if (i != -761405123) {
            if (i != 364083073) {
                if (i != 1041346555) {
                    bidVar = null;
                } else {
                    bidVar = new bid();
                }
            } else {
                bidVar = new bid();
            }
        } else {
            bidVar = new bid();
        }
        return (bid) TLObject.TLdeserialize("updates.ChannelDifference", bidVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "updates.getChannelDifference";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(51854712);
        int flag = TLObject.setFlag(this.flags, 1, this.force);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        ((mub) this.filter).getClass();
        outputSerializedData.writeInt32(-1798033689);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.limit);
    }
}
