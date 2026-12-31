package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class k0c extends i0c {
    @Override
    public final String getName() {
        return "inputChatPhotoEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(480546647);
    }
}
