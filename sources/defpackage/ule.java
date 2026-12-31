package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ule extends TLMethod {
    public q6c stickerset;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return dpd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickers.renameStickerSet";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(306912256);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
    }
}
