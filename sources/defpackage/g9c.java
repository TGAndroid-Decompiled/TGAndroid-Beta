package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class g9c extends b9c {
    @Override
    public final String getName() {
        return "inputUserSelf";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-138301121);
    }
}
