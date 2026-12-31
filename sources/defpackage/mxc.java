package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class mxc extends fwc {
    public static final int constructor = 825922887;

    @Override
    public String getName() {
        return "starGift";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.limited = TLObject.hasFlag(readInt32, 1);
        this.sold_out = TLObject.hasFlag(this.flags, 2);
        this.birthday = TLObject.hasFlag(this.flags, 4);
        this.require_premium = TLObject.hasFlag(this.flags, 128);
        this.limited_per_user = TLObject.hasFlag(this.flags, 256);
        this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
        this.auction = TLObject.hasFlag(this.flags, 2048);
        this.is_new = TLObject.hasFlag(this.flags, 16384);
        this.id = inputSerializedData.readInt64(z);
        this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.stars = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.availability_remains = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.availability_resale = inputSerializedData.readInt64(z);
        }
        this.convert_stars = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.first_sale_date = inputSerializedData.readInt32(z);
            this.last_sale_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.upgrade_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.resell_min_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.released_by = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.per_user_total = inputSerializedData.readInt32(z);
            this.per_user_remains = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.locked_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.auction_slug = inputSerializedData.readString(z);
            this.gifts_per_round = inputSerializedData.readInt32(z);
            this.auction_start_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.upgrade_variants = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-1342872680 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.background = (jxc) TLObject.TLdeserialize("starGiftBackground", tLObject, inputSerializedData, readInt322, z);
        }
        roe.a(this);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(825922887);
        int flag = TLObject.setFlag(this.flags, 1, this.limited);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.require_premium);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.limited_per_user);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 1024, this.peer_color_available);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 2048, this.auction);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 16384, this.is_new);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 8, this.can_upgrade);
        this.flags = flag9;
        if (this.background != null) {
            z = true;
        } else {
            z = false;
        }
        int flag10 = TLObject.setFlag(flag9, 8192, z);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        outputSerializedData.writeInt64(this.id);
        this.sticker.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.stars);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.availability_remains);
            outputSerializedData.writeInt32(this.availability_total);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.availability_resale);
        }
        outputSerializedData.writeInt64(this.convert_stars);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.first_sale_date);
            outputSerializedData.writeInt32(this.last_sale_date);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.upgrade_stars);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.resell_min_stars);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.released_by.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt32(this.per_user_total);
            outputSerializedData.writeInt32(this.per_user_remains);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.locked_until_date);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.auction_slug);
            outputSerializedData.writeInt32(this.gifts_per_round);
            outputSerializedData.writeInt32(this.auction_start_date);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            outputSerializedData.writeInt32(this.upgrade_variants);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.background.serializeToStream(outputSerializedData);
        }
    }
}
