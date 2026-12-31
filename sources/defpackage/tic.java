package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class tic extends qic {
    @Override
    public final String getName() {
        return "inputMessagesFilterGif";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-3644025);
    }
}
