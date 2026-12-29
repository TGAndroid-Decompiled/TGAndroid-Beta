package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class thc extends aec {
    public boolean accepted;
    public String dapp_name;
    public boolean declined;
    public int expires;
    public long session_id;
    public String topic;
    public String trace_id;

    @Override
    public final String getName() {
        return "messageActionWalletTonConnectRequest";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.accepted = TLObject.hasFlag(readInt32, 4);
        this.declined = TLObject.hasFlag(this.flags, 8);
        this.session_id = inputSerializedData.readInt64(z);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.topic = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.trace_id = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.dapp_name = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(1773716671);
        int flag = TLObject.setFlag(this.flags, 4, this.accepted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.declined);
        this.flags = flag2;
        boolean z3 = false;
        if (this.topic != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z);
        this.flags = flag3;
        if (this.trace_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z2);
        this.flags = flag4;
        if (this.dapp_name != null) {
            z3 = true;
        }
        int flag5 = TLObject.setFlag(flag4, 16, z3);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.topic);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.trace_id);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.dapp_name);
        }
    }
}
