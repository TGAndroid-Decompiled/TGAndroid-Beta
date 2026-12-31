package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class sid extends qid {
    @Override
    public final String getName() {
        return "ephemeral.welcomeMessagesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1509940017);
    }
}
