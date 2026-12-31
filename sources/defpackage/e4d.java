package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class e4d extends a2d {
    @Override
    public final String getName() {
        return "updateFavedStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-451831443);
    }
}
