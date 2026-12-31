package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class uwb extends rwb {
    @Override
    public final String getName() {
        return "emojiStatusEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(769727150);
    }
}
