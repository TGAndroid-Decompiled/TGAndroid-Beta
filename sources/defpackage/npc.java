package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class npc extends lpc {
    @Override
    public final String getName() {
        return "starGiftAttributeRarityEpic";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2029777832);
    }
}
