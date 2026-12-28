package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ead extends cad {
    @Override
    public final String getName() {
        return "messages.availableEffectsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-772957605);
    }
}
