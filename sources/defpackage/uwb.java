package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class uwb extends twb {
    @Override
    public final String getName() {
        return "channelMessagesFilterEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1798033689);
    }
}
