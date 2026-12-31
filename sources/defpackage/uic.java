package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class uic extends qic {
    @Override
    public final String getName() {
        return "inputMessagesFilterMusic";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(928101534);
    }
}
