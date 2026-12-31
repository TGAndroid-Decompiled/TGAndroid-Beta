package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qmc extends pmc {
    @Override
    public final String getName() {
        return "paidReactionPrivacyAnonymous";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(520887001);
    }
}
