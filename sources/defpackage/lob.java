package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class lob extends tnb {
    public fyb topic;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionCreateTopic";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.topic = fyb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1483767080);
        this.topic.serializeToStream(outputSerializedData);
    }
}
