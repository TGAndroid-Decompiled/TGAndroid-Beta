package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class ted extends TLMethod {
    public ArrayList<TL_stars.StarGiftAttributeId> attributes;
    private int flags;
    public ArrayList<Long> gift_ids;
    public int gift_num;
    public int limit;
    public boolean offerable;
    public String offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-16212822 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.gifts = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (epc) TLObject.TLdeserialize("payments.unlistedStarGifts", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getUnlistedStarGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-73466747);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.offerable);
        this.flags = flag;
        ArrayList<TL_stars.StarGiftAttributeId> arrayList = this.attributes;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        if (this.gift_num == 0) {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serializeLong(outputSerializedData, this.gift_ids);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
