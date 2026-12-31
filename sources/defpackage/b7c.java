package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class b7c extends q6c {
    @Override
    public final String getName() {
        return "inputStickerSetPremiumGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-930399486);
    }
}
