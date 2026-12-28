package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class hac extends fac {
    @Override
    public final String getName() {
        return "joinChatBotResultDeclined";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(251265428);
    }
}
