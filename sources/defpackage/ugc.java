package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public class ugc extends aec {
    public static final int constructor = -366202413;
    public boolean auction_acquired;
    public boolean can_upgrade;
    public long convert_stars;
    public boolean converted;
    public boolean forceIn;
    public ukc from_id;
    public TL_stars.StarGift gift;
    public int gift_msg_id;
    public int gift_num;
    public TLRPC.TL_textWithEntities message;
    public boolean name_hidden;
    public ukc peer;
    public boolean prepaid_upgrade;
    public String prepaid_upgrade_hash;
    public boolean refunded;
    public boolean saved;
    public long saved_id;
    public ukc to_id;
    public int upgrade_msg_id;
    public boolean upgrade_separate;
    public long upgrade_stars;
    public boolean upgraded;

    @Override
    public String getName() {
        return "messageActionStarGift";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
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
        if (TLObject.hasFlag(this.flags, 524288)) {
            this.gift_num = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-366202413);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.name_hidden);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.saved);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.converted);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.upgraded);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 512, this.refunded);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 1024, this.can_upgrade);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 8192, this.prepaid_upgrade);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 65536, this.upgrade_separate);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 131072, this.auction_acquired);
        this.flags = flag9;
        if (this.to_id == null) {
            z = false;
        }
        int flag10 = TLObject.setFlag(flag9, 262144, z);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        this.gift.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.convert_stars);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.upgrade_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt64(this.upgrade_stars);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.saved_id);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            outputSerializedData.writeString(this.prepaid_upgrade_hash);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.gift_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.to_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
    }
}
