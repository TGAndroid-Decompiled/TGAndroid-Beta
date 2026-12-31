package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class hbc extends gac {
    @Override
    public final String getName() {
        return "messageActionContactSignUp";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-202219658);
    }
}
