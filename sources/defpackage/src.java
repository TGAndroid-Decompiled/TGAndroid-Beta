package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class src extends rrc {
    @Override
    public final String getName() {
        return "stickerSetCovered";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = TLRPC.StickerSet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.cover = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1678812626);
        this.set.serializeToStream(outputSerializedData);
        this.cover.serializeToStream(outputSerializedData);
    }
}
