package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class c7d extends a7d {
    @Override
    public final String getName() {
        return "account.savedRingtonesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-67704655);
    }
}
