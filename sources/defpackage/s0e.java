package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class s0e extends TLMethod {
    private int flags;
    public String ios_push_secret;
    public String phone_code_hash;
    public String phone_number;
    public String play_integrity_token;
    public String safety_net_token;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override
    public final String getName() {
        return "auth.requestFirebaseSms";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(-1908857314);
        int i = this.flags;
        boolean z3 = false;
        if (this.safety_net_token != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.play_integrity_token != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 4, z2);
        this.flags = flag2;
        if (this.ios_push_secret != null) {
            z3 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z3);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.safety_net_token);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.play_integrity_token);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.ios_push_secret);
        }
    }
}
