package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class bcc extends x9c {
    @Override
    public final String getName() {
        return "updateFavedStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-451831443);
    }
}
