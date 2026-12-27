package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d6c extends c6c {
    @Override
    public final String getName() {
        return "notificationSoundDefault";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1746354498);
    }
}
