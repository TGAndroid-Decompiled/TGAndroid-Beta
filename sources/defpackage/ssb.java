package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ssb extends qsb {
    @Override
    public final String getName() {
        return "botAppNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1571189943);
    }
}
