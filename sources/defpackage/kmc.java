package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class kmc extends emc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-1048577);
        this.flags = readInt32;
        this.name_hidden = TLObject.hasFlag(readInt32, 1);
        this.unsaved = TLObject.hasFlag(this.flags, 32);
        this.refunded = TLObject.hasFlag(this.flags, 512);
        this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
        this.pinned_to_top = TLObject.hasFlag(this.flags, 4096);
        this.upgrade_separate = TLObject.hasFlag(this.flags, 131072);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.saved_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.convert_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.upgrade_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.can_export_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.transfer_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.can_transfer_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.can_resell_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.collection_id = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.prepaid_upgrade_hash = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.drop_original_details_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            this.gift_num = inputSerializedData.readInt32(z);
        }
    }
}
