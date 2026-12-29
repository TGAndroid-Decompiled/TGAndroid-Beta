package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ihc extends ugc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-524289);
        this.flags = readInt32;
        this.name_hidden = TLObject.hasFlag(readInt32, 1);
        this.saved = TLObject.hasFlag(this.flags, 4);
        this.converted = TLObject.hasFlag(this.flags, 8);
        this.upgraded = TLObject.hasFlag(this.flags, 32);
        this.refunded = TLObject.hasFlag(this.flags, 512);
        this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
        this.prepaid_upgrade = TLObject.hasFlag(this.flags, 8192);
        this.upgrade_separate = TLObject.hasFlag(this.flags, 65536);
        this.auction_acquired = TLObject.hasFlag(this.flags, 131072);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.convert_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.upgrade_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.upgrade_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.saved_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.prepaid_upgrade_hash = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.gift_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.to_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
