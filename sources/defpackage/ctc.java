package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class ctc extends TLObject {
    public long bot_id;
    public int commission_permille;
    public TL_stars.StarsAmount daily_revenue_per_user = TL_stars.StarsAmount.ofStars(0);
    public int duration_months;
    public int end_date;
    public int flags;

    public static ctc a(InputSerializedData inputSerializedData, int i, boolean z) {
        ctc ctcVar;
        if (-586389774 != i) {
            ctcVar = null;
        } else {
            ctcVar = new ctc();
        }
        return (ctc) TLObject.TLdeserialize("starRefProgram", ctcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "starRefProgram";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.commission_permille = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.duration_months = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.end_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.daily_revenue_per_user = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-586389774);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt32(this.commission_permille);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.duration_months);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.end_date);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.daily_revenue_per_user.serializeToStream(outputSerializedData);
        }
    }
}
