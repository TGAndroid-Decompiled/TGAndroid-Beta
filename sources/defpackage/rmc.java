package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class rmc extends pmc {
    @Override
    public final String getName() {
        return "paidReactionPrivacyDefault";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(543872158);
    }
}
