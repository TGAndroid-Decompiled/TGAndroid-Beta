package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class c4d extends a4d {
    @Override
    public final String getName() {
        return "account.savedMusicIdsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1338514798);
    }
}
