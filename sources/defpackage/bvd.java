package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class bvd extends avd {
    @Override
    public final String getName() {
        return "walletStakingInfo";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.halted = TLObject.hasFlag(readInt32, 1);
        this.deposits_closed = TLObject.hasFlag(this.flags, 2);
        this.apr = inputSerializedData.readDouble(z);
        this.staked = inputSerializedData.readInt64(z);
        this.available = inputSerializedData.readInt64(z);
        this.pending_ton = inputSerializedData.readInt64(z);
        this.round_closes_at = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.daily_profit = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.monthly_profit = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.earned_total = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-653652662);
        int flag = TLObject.setFlag(this.flags, 1, this.halted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.deposits_closed);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeDouble(this.apr);
        outputSerializedData.writeInt64(this.staked);
        outputSerializedData.writeInt64(this.available);
        outputSerializedData.writeInt64(this.pending_ton);
        outputSerializedData.writeInt32(this.round_closes_at);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.daily_profit);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.monthly_profit);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.earned_total);
        }
    }
}
