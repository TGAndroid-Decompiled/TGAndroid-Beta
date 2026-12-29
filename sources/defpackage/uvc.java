package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class uvc extends rvc {
    @Override
    public final String getName() {
        return "updateAttachMenuBots";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(397910539);
    }
}
