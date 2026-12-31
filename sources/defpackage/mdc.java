package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mdc extends ldc {
    public final byte a;

    public mdc(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-524225);
                this.flags = readInt32;
                this.upgrade = TLObject.hasFlag(readInt32, 1);
                this.transferred = TLObject.hasFlag(this.flags, 2);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.refunded = TLObject.hasFlag(this.flags, 32);
                this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                    return;
                }
                return;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-524033);
                this.flags = readInt322;
                this.upgrade = TLObject.hasFlag(readInt322, 1);
                this.transferred = TLObject.hasFlag(this.flags, 2);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.refunded = TLObject.hasFlag(this.flags, 32);
                this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    this.saved_id = inputSerializedData.readInt64(z);
                    return;
                }
                return;
            case 2:
                int readInt323 = inputSerializedData.readInt32(z) & (-522241);
                this.flags = readInt323;
                this.upgrade = TLObject.hasFlag(readInt323, 1);
                this.transferred = TLObject.hasFlag(this.flags, 2);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.refunded = TLObject.hasFlag(this.flags, 32);
                this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.resale_amount = zbi.b(inputSerializedData.readInt64(z));
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 1024)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            case 3:
                int readInt324 = inputSerializedData.readInt32(z) & (-520193);
                this.flags = readInt324;
                this.upgrade = TLObject.hasFlag(readInt324, 1);
                this.transferred = TLObject.hasFlag(this.flags, 2);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.refunded = TLObject.hasFlag(this.flags, 32);
                this.prepaid_upgrade = TLObject.hasFlag(this.flags, 2048);
                this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.resale_amount = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 1024)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            case 4:
                int readInt325 = inputSerializedData.readInt32(z) & (-491521);
                this.flags = readInt325;
                this.upgrade = TLObject.hasFlag(readInt325, 1);
                this.transferred = TLObject.hasFlag(this.flags, 2);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.refunded = TLObject.hasFlag(this.flags, 32);
                this.prepaid_upgrade = TLObject.hasFlag(this.flags, 2048);
                this.assigned = TLObject.hasFlag(this.flags, 8192);
                this.from_offer = TLObject.hasFlag(this.flags, 16384);
                this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.resale_amount = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 1024)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4096)) {
                    this.drop_original_details_stars = inputSerializedData.readInt64(z);
                    return;
                }
                return;
            default:
                int readInt326 = inputSerializedData.readInt32(z) & (-393217);
                this.flags = readInt326;
                this.upgrade = TLObject.hasFlag(readInt326, 1);
                this.transferred = TLObject.hasFlag(this.flags, 2);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.refunded = TLObject.hasFlag(this.flags, 32);
                this.prepaid_upgrade = TLObject.hasFlag(this.flags, 2048);
                this.assigned = TLObject.hasFlag(this.flags, 8192);
                this.from_offer = TLObject.hasFlag(this.flags, 16384);
                this.craft = TLObject.hasFlag(this.flags, 65536);
                this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.resale_amount = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                    return;
                }
                return;
        }
    }
}
