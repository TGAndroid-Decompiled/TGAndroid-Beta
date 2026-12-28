package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class q3d extends TLObject {
    public String email;
    public int flags;
    public String hint;
    public vhc new_algo;
    public byte[] new_password_hash;
    public enc new_secure_settings;

    @Override
    public final String getName() {
        return "account.passwordInputSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.new_algo = vhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_password_hash = inputSerializedData.readByteArray(z);
            this.hint = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.email = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (354925740 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.new_secure_settings = (enc) TLObject.TLdeserialize("secureSecretSettings", tLObject, inputSerializedData, readInt322, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1036572727);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.new_algo.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.new_password_hash);
            outputSerializedData.writeString(this.hint);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.email);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.new_secure_settings.serializeToStream(outputSerializedData);
        }
    }
}
