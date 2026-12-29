package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class muc extends juc {
    @Override
    public final String getName() {
        return "stickerSetMultiCovered";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = TLRPC.StickerSet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.covers = Vector.deserialize(inputSerializedData, new nfe((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(872932635);
        this.set.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.covers);
    }
}
