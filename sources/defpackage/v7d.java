package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class v7d extends t7d {
    @Override
    public final String getName() {
        return "ephemeral.welcomeMessagesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1509940017);
    }
}
