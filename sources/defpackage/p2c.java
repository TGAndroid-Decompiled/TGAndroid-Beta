package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class p2c extends n2c {
    @Override
    public final String getName() {
        return "inputChatPhotoEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(480546647);
    }
}
