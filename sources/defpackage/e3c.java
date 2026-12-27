package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class e3c extends d3c {
    @Override
    public final String getName() {
        return "feedItemInterestCategories";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1810307195);
    }
}
