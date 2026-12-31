package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class gpd extends epd {
    @Override
    public final String getName() {
        return "messages.stickerSetInstallResultSuccess";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(946083368);
    }
}
