package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class kzb extends izb {
    @Override
    public final String getName() {
        return "emojiListNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1209970170);
    }
}
