package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qpc extends lpc {
    @Override
    public final String getName() {
        return "starGiftAttributeRarityUncommon";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-607231095);
    }
}
