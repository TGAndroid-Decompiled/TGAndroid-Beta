package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class k5d extends a2d {
    public dpd stickerset;

    @Override
    public final String getName() {
        return "updateNewStickerSet";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = dpd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1753886890);
        this.stickerset.serializeToStream(outputSerializedData);
    }
}
