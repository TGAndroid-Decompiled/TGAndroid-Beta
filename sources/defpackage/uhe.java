package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class uhe extends TLMethod {
    public ArrayList<jwc> attributes;
    public int collection_id;
    public boolean exclude_hosted;
    public boolean exclude_saved;
    public boolean exclude_unique;
    public boolean exclude_unlimited;
    public boolean exclude_unsaved;
    public boolean exclude_unupgradable;
    public boolean exclude_upgradable;
    public int flags;
    public ArrayList<Long> gift_ids;
    public int limit;
    public String offset;
    public h4c peer;
    public boolean peer_color_available;
    public boolean sort_by_value;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return uqd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getSavedStarGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-738682616);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_unsaved);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.exclude_saved);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.exclude_unlimited);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.exclude_unique);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.sort_by_value);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.exclude_upgradable);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.exclude_unupgradable);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 512, this.peer_color_available);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1024, this.exclude_hosted);
        this.flags = flag9;
        ArrayList<Long> arrayList = this.gift_ids;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        int flag10 = TLObject.setFlag(flag9, 2048, z);
        this.flags = flag10;
        ArrayList<jwc> arrayList2 = this.attributes;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            z2 = false;
        }
        int flag11 = TLObject.setFlag(flag10, 4096, z2);
        this.flags = flag11;
        outputSerializedData.writeInt32(flag11);
        if (TLObject.hasFlag(this.flags, 2048)) {
            Vector.serializeLong(outputSerializedData, this.gift_ids);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.collection_id);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
