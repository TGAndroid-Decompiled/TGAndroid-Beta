package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class e8c extends x7c {
    @Override
    public final String getName() {
        return "inputStickerSetEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-4838507);
    }
}
