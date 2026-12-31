package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class rwc extends nwc {
    @Override
    public final String getName() {
        return "starGiftAttributeRarityRare";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-259174037);
    }
}
