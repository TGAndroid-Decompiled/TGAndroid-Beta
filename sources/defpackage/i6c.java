package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class i6c extends TLObject {
    public boolean airplane;
    public boolean cellular;
    private int flags;
    public String network_mcc_mnc;
    public boolean roaming;
    public boolean vpn;
    public boolean wifi;

    @Override
    public final String getName() {
        return "inputSimEnvironment";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.wifi = TLObject.hasFlag(readInt32, 1);
        this.cellular = TLObject.hasFlag(this.flags, 2);
        this.vpn = TLObject.hasFlag(this.flags, 4);
        this.roaming = TLObject.hasFlag(this.flags, 8);
        this.airplane = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.network_mcc_mnc = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1799126836);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.wifi);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.cellular);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.vpn);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.roaming);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.airplane);
        this.flags = flag5;
        if (this.network_mcc_mnc == null) {
            z = false;
        }
        int flag6 = TLObject.setFlag(flag5, 32, z);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.network_mcc_mnc);
        }
    }
}
