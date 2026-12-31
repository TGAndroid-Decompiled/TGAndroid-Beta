package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qwb extends owb {
    @Override
    public final String getName() {
        return "emojiListNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1209970170);
    }
}
