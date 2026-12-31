package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class pwc extends nwc {
    @Override
    public final String getName() {
        return "starGiftAttributeRarityEpic";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2029777832);
    }
}
