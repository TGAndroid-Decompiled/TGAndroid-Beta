package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class htc extends TLObject {
    private int flags;
    public int next_withdrawal_at;
    public boolean withdrawal_enabled;
    public TL_stars.StarsAmount current_balance = new TL_stars.TL_starsAmount();
    public TL_stars.StarsAmount available_balance = new TL_stars.TL_starsAmount();
    public TL_stars.StarsAmount overall_revenue = new TL_stars.TL_starsAmount();

    @Override
    public final String getName() {
        return "starsRevenueStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.withdrawal_enabled = TLObject.hasFlag(readInt32, 1);
        this.current_balance = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.available_balance = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.overall_revenue = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_withdrawal_at = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-21080943);
        int flag = TLObject.setFlag(this.flags, 1, this.withdrawal_enabled);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.current_balance.serializeToStream(outputSerializedData);
        this.available_balance.serializeToStream(outputSerializedData);
        this.overall_revenue.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.next_withdrawal_at);
        }
    }
}
