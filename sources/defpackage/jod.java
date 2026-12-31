package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class jod extends hod {
    @Override
    public final String getName() {
        return "messages.recentStickersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(186120336);
    }
}
