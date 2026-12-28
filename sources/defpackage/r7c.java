package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class r7c extends TLObject {
    public static final int a = 0;
    public String carrier;
    public boolean data_default;
    public boolean embedded;
    public int flags;
    public String home_mcc_mnc;
    public boolean number_matches;
    public boolean number_readable;
    public int sim_state;
    public int slot_index;
    public int subscription_id;

    @Override
    public final String getName() {
        return "inputSimSlot";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.embedded = TLObject.hasFlag(readInt32, 2);
        this.number_readable = TLObject.hasFlag(this.flags, 16);
        this.number_matches = TLObject.hasFlag(this.flags, 32);
        this.data_default = TLObject.hasFlag(this.flags, 64);
        this.slot_index = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.sim_state = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.subscription_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.home_mcc_mnc = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.carrier = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(2062611199);
        int flag = TLObject.setFlag(this.flags, 2, this.embedded);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.number_readable);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.number_matches);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 64, this.data_default);
        this.flags = flag4;
        boolean z2 = false;
        if (this.home_mcc_mnc != null) {
            z = true;
        } else {
            z = false;
        }
        int flag5 = TLObject.setFlag(flag4, 4, z);
        this.flags = flag5;
        if (this.carrier != null) {
            z2 = true;
        }
        int flag6 = TLObject.setFlag(flag5, 8, z2);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt32(this.slot_index);
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt32(this.sim_state);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.subscription_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.home_mcc_mnc);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.carrier);
        }
    }
}
