package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class s9d extends q9d {
    @Override
    public final String getName() {
        return "userProfilePhotoEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1326562017);
    }
}
