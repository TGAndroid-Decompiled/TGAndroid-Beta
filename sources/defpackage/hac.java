package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class hac extends gac {
    @Override
    public final String getName() {
        return "messageActionAttachMenuBotAllowed";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-404267113);
    }
}
