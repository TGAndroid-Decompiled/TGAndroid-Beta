package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class o6c extends h6c {
    public oac stickerset;
    public int thumb_version;

    @Override
    public final String getName() {
        return "inputStickerSetThumb";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.thumb_version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1652231205);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.thumb_version);
    }
}
