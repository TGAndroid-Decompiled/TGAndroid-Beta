package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vac extends gac {
    @Override
    public final String getName() {
        return "messageActionChatDeletePhoto";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1780220945);
    }
}
