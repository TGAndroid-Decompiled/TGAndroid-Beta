package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class lxb extends TLObject {
    public boolean allow_app_hash;
    public boolean allow_firebase;
    public boolean allow_flashcall;
    public boolean allow_missed_call;
    public boolean app_sandbox;
    public boolean current_number;
    public int flags;
    public ArrayList<byte[]> logout_tokens = new ArrayList<>();
    public s7c sim_status;
    public String token;
    public boolean unknown_number;

    @Override
    public final String getName() {
        return "codeSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.allow_flashcall = TLObject.hasFlag(readInt32, 1);
        this.current_number = TLObject.hasFlag(this.flags, 2);
        this.allow_app_hash = TLObject.hasFlag(this.flags, 16);
        this.allow_missed_call = TLObject.hasFlag(this.flags, 32);
        this.allow_firebase = TLObject.hasFlag(this.flags, 128);
        this.unknown_number = TLObject.hasFlag(this.flags, 512);
        if (TLObject.hasFlag(this.flags, 64)) {
            this.logout_tokens = Vector.deserializeByteArray(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.token = inputSerializedData.readString(z);
            this.app_sandbox = inputSerializedData.readBool(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-1093926184 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.sim_status = (s7c) TLObject.TLdeserialize("inputSimStatus", tLObject, inputSerializedData, readInt322, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-248432887);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.allow_flashcall);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.current_number);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.allow_app_hash);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.allow_missed_call);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 128, this.allow_firebase);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 512, this.unknown_number);
        this.flags = flag6;
        if (this.sim_status == null) {
            z = false;
        }
        int flag7 = TLObject.setFlag(flag6, 1024, z);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        if (TLObject.hasFlag(this.flags, 64)) {
            Vector.serializeByteArray(outputSerializedData, this.logout_tokens);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeString(this.token);
            outputSerializedData.writeBool(this.app_sandbox);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.sim_status.serializeToStream(outputSerializedData);
        }
    }
}
