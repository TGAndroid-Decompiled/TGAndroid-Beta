package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qrc extends nrc {
    @Override
    public final String getName() {
        return "requirementToContactPremium";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-444472087);
    }
}
