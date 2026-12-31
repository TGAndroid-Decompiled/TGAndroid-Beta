package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class b8c extends w7c {
    @Override
    public final String getName() {
        return "inputUserSelf";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-138301121);
    }
}
