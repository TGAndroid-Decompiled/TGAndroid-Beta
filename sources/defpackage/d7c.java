package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d7c extends q6c {
    @Override
    public final String getName() {
        return "inputStickerSetTonGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(485912992);
    }
}
