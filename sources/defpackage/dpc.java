package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class dpc extends TLObject {
    public int flags;
    public boolean query_is_free;
    public int remains;
    public long stars_amount;
    public int total_daily;
    public int wait_till;

    public static dpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1040931690 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (dpc) TLObject.TLdeserialize("searchPostsFlood", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "searchPostsFlood";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.query_is_free = TLObject.hasFlag(readInt32, 1);
        this.total_daily = inputSerializedData.readInt32(z);
        this.remains = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wait_till = inputSerializedData.readInt32(z);
        }
        this.stars_amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1040931690);
        int flag = TLObject.setFlag(this.flags, 1, this.query_is_free);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.total_daily);
        outputSerializedData.writeInt32(this.remains);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.wait_till);
        }
        outputSerializedData.writeInt64(this.stars_amount);
    }
}
