package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class nxc extends fwc {
    public static final int constructor = -957108301;

    @Override
    public String getName() {
        return "starGiftUnique";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.require_premium = TLObject.hasFlag(readInt32, 64);
        this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
        this.theme_available = TLObject.hasFlag(this.flags, 512);
        this.burned = TLObject.hasFlag(this.flags, 16384);
        this.crafted = TLObject.hasFlag(this.flags, 32768);
        this.onchain_sale = TLObject.hasFlag(this.flags, 131072);
        this.fixed_sale = TLObject.hasFlag(this.flags, 524288);
        this.my_sale = TLObject.hasFlag(this.flags, 2097152);
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.offer_min_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.fee_bps = inputSerializedData.readInt32(z);
        }
        this.id = inputSerializedData.readInt64(z);
        this.gift_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.slug = inputSerializedData.readString(z);
        this.num = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.owner_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.owner_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.owner_address = inputSerializedData.readString(z);
        }
        this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 18), z);
        this.availability_issued = inputSerializedData.readInt32(z);
        this.availability_total = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gift_address = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.resell_amount = Vector.deserialize(inputSerializedData, new une((byte) 19), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.released_by = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.value_amount = inputSerializedData.readInt64(z);
            this.value_currency = inputSerializedData.readString(z);
            this.value_usd_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.theme_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.peer_color = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.host_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.offer_min_stars = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.craft_chance_permille = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.value_week_ago_usd_amount = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-957108301);
        int flag = TLObject.setFlag(this.flags, 64, this.require_premium);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 128, this.resale_ton_only);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 512, this.theme_available);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16384, this.burned);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32768, this.crafted);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 131072, this.onchain_sale);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 524288, this.fixed_sale);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 2097152, this.my_sale);
        this.flags = flag8;
        ArrayList<xxc> arrayList = this.resell_amount;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        int flag9 = TLObject.setFlag(flag8, 16, z);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt64(this.offer_min_amount);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            outputSerializedData.writeInt32(this.fee_bps);
        }
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.gift_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt32(this.num);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.owner_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.owner_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.owner_address);
        }
        Vector.serialize(outputSerializedData, this.attributes);
        outputSerializedData.writeInt32(this.availability_issued);
        outputSerializedData.writeInt32(this.availability_total);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.gift_address);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.resell_amount);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.released_by.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt64(this.value_amount);
            outputSerializedData.writeString(this.value_currency);
            outputSerializedData.writeInt64(this.value_usd_amount);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.theme_peer.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.peer_color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.host_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            outputSerializedData.writeInt32(this.offer_min_stars);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeInt32(this.craft_chance_permille);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            outputSerializedData.writeInt64(this.value_week_ago_usd_amount);
        }
    }
}
