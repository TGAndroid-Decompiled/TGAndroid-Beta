package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class onc extends mnc {
    @Override
    public final String getName() {
        return "messages.stickerSetInstallResultSuccess";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(946083368);
    }
}
