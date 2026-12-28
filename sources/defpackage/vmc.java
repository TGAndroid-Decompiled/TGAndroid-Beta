package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vmc extends umc {
    public byte[] salt;

    @Override
    public final String getName() {
        return "securePasswordKdfAlgoPBKDF2HMACSHA512iter100000";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.salt = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1141711456);
        outputSerializedData.writeByteArray(this.salt);
    }
}
