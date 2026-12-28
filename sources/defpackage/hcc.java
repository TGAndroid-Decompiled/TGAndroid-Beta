package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class hcc extends ibc {
    @Override
    public final String getName() {
        return "messageActionContactSignUp";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-202219658);
    }
}
