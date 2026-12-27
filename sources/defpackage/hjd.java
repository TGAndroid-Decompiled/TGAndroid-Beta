package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hjd extends TLMethod {
    public TLRPC.InputChannel channel;
    public TLRPC.ChannelMessagesFilter filter;
    private int flags;
    public boolean force;
    public int limit;
    public int pts;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.updates_ChannelDifference.TLdeserialize(inputSerializedData, i, z);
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
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.limit);
    }
}
