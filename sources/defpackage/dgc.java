package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class dgc extends agc {
    @Override
    public final String getName() {
        return "inputMessagesFilterGif";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-3644025);
    }
}
