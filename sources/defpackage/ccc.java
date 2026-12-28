package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ccc extends ibc {
    @Override
    public final String getName() {
        return "messageActionChatJoinedByRequest";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-339958837);
    }
}
