package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class i4d extends g4d {
    @Override
    public final String getName() {
        return "account.savedRingtonesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-67704655);
    }
}
