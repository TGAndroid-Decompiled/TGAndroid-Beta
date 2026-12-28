package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class r3d extends TLObject {
    public String email;
    private int flags;
    public enc secure_settings;

    @Override
    public final String getName() {
        return "account.passwordSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.email = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (354925740 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.secure_settings = (enc) TLObject.TLdeserialize("secureSecretSettings", tLObject, inputSerializedData, readInt322, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1705233435);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.email);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.secure_settings.serializeToStream(outputSerializedData);
        }
    }
}
