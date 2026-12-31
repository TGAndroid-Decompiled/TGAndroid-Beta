package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class efd extends cfd {
    @Override
    public final String getName() {
        return "account.savedRingtonesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-67704655);
    }
}
