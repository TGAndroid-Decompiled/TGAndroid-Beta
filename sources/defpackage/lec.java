package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class lec extends gec {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-393217);
        this.flags = readInt32;
        this.upgrade = TLObject.hasFlag(readInt32, 1);
        this.transferred = TLObject.hasFlag(this.flags, 2);
        this.saved = TLObject.hasFlag(this.flags, 4);
        this.refunded = TLObject.hasFlag(this.flags, 32);
        this.prepaid_upgrade = TLObject.hasFlag(this.flags, 2048);
        this.assigned = TLObject.hasFlag(this.flags, 8192);
        this.from_offer = TLObject.hasFlag(this.flags, 16384);
        this.craft = TLObject.hasFlag(this.flags, 65536);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.can_export_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.transfer_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.saved_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.resale_amount = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.can_transfer_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.can_resell_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.drop_original_details_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.can_craft_at = inputSerializedData.readInt32(z);
        }
    }
}
