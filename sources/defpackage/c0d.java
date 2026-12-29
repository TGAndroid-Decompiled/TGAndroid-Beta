package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class c0d extends rvc {
    @Override
    public final String getName() {
        return "updateReadFeaturedStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1461528386);
    }
}
