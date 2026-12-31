package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ijc extends fjc {
    @Override
    public final String getName() {
        return "notificationSoundNone";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1863070943);
    }
}
