package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ole extends TLMethod {
    public r6c sticker;
    public q6c stickerset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return dpd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickers.addStickerToSet";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2041315650);
        this.stickerset.serializeToStream(outputSerializedData);
        this.sticker.serializeToStream(outputSerializedData);
    }
}
