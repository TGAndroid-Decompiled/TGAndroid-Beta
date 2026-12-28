package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qgc extends pgc {
    @Override
    public final String getName() {
        return "notificationSoundDefault";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1746354498);
    }
}
