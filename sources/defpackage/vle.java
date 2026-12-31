package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vle extends TLMethod {
    public r6c new_sticker;
    public c1c sticker;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return dpd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickers.replaceSticker";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1184253338);
        this.sticker.serializeToStream(outputSerializedData);
        this.new_sticker.serializeToStream(outputSerializedData);
    }
}
