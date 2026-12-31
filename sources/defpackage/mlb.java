package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class mlb extends jlb {
    @Override
    public final String getName() {
        return "botAppNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1571189943);
    }
}
