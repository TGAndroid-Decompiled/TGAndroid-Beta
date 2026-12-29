package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vic extends sic {
    @Override
    public final String getName() {
        return "inputMessagesFilterGif";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-3644025);
    }
}
