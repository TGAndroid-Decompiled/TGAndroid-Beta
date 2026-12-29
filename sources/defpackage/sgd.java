package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class sgd extends qgd {
    @Override
    public final String getName() {
        return "messages.sponsoredMessagesEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(406407439);
    }
}
