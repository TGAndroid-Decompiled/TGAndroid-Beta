package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ghc extends ugc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-1046529);
        this.flags = readInt32;
        this.name_hidden = TLObject.hasFlag(readInt32, 1);
        this.saved = TLObject.hasFlag(this.flags, 4);
        this.converted = TLObject.hasFlag(this.flags, 8);
        this.upgraded = TLObject.hasFlag(this.flags, 32);
        this.refunded = TLObject.hasFlag(this.flags, 512);
        this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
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
    }
}
