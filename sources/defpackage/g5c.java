package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class g5c extends e5c {
    @Override
    public final String getName() {
        return "inputChatPhotoEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(480546647);
    }
}
