package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class kvb extends mub {
    public TLRPC.ForumTopic new_topic;
    public TLRPC.ForumTopic prev_topic;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionEditTopic";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_topic = TLRPC.ForumTopic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_topic = TLRPC.ForumTopic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-261103096);
        this.prev_topic.serializeToStream(outputSerializedData);
        this.new_topic.serializeToStream(outputSerializedData);
    }
}
