package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class rob extends tnb {
    public fyb new_topic;
    public fyb prev_topic;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionEditTopic";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_topic = fyb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_topic = fyb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-261103096);
        this.prev_topic.serializeToStream(outputSerializedData);
        this.new_topic.serializeToStream(outputSerializedData);
    }
}
