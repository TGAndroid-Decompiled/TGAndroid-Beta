package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qec extends x9c {
    @Override
    public final String getName() {
        return "updateRecentReactions";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1870160884);
    }
}
