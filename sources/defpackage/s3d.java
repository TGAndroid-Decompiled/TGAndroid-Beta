package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class s3d extends p3d {
    int flags;

    @Override
    public final String getName() {
        return "account.password";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_recovery = TLObject.hasFlag(readInt32, 1);
        this.has_secure_values = TLObject.hasFlag(this.flags, 2);
        this.has_password = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.current_algo = vhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.srp_B = inputSerializedData.readByteArray(z);
            this.srp_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.hint = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.email_unconfirmed_pattern = inputSerializedData.readString(z);
        }
        this.new_algo = vhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_secure_algo = umc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.secure_random = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.pending_reset_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.login_email_pattern = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1787080453);
        int flag = TLObject.setFlag(this.flags, 1, this.has_recovery);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.has_secure_values);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.has_password);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.current_algo.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.srp_B);
            outputSerializedData.writeInt64(this.srp_id);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.hint);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.email_unconfirmed_pattern);
        }
        this.new_algo.serializeToStream(outputSerializedData);
        this.new_secure_algo.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.secure_random);
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.pending_reset_date);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.login_email_pattern);
        }
    }
}
