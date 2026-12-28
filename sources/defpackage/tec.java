package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class tec extends ibc {
    public boolean balance_too_low;
    public TL_stars.StarsAmount price;
    public String reject_comment;
    public boolean rejected;
    public int schedule_date;

    @Override
    public final String getName() {
        return "messageActionSuggestedPostApproval";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.rejected = TLObject.hasFlag(readInt32, 1);
        this.balance_too_low = TLObject.hasFlag(this.flags, 2);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reject_comment = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.schedule_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.price = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-293988970);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.rejected);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.balance_too_low);
        this.flags = flag2;
        if (this.reject_comment != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        if (this.price == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 16, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.reject_comment);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.price.serializeToStream(outputSerializedData);
        }
    }
}
