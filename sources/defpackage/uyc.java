package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class uyc extends kyc {
    public static final int constructor = 1093423351;

    @Override
    public String getName() {
        return "starsTransaction";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.refund = TLObject.hasFlag(readInt32, 8);
        this.pending = TLObject.hasFlag(this.flags, 16);
        this.failed = TLObject.hasFlag(this.flags, 64);
        this.gift = TLObject.hasFlag(this.flags, 1024);
        this.reaction = TLObject.hasFlag(this.flags, 2048);
        this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
        this.business_transfer = TLObject.hasFlag(this.flags, 2097152);
        this.stargift_resale = TLObject.hasFlag(this.flags, 4194304);
        this.posts_search = TLObject.hasFlag(this.flags, 16777216);
        this.stargift_prepaid_upgrade = TLObject.hasFlag(this.flags, 33554432);
        this.stargift_drop_original_details = TLObject.hasFlag(this.flags, 67108864);
        this.phonegroup_message = TLObject.hasFlag(this.flags, 134217728);
        this.stargift_auction_bid = TLObject.hasFlag(this.flags, 268435456);
        this.offer = TLObject.hasFlag(this.flags, 536870912);
        this.id = inputSerializedData.readString(z);
        this.amount = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.peer = lyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.transaction_date = inputSerializedData.readInt32(z);
            this.transaction_url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.bot_payload = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.extended_media = Vector.deserialize(inputSerializedData, new nkb((byte) 27), z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.subscription_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.giveaway_post_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.stargift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.floodskip_number = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.starref_commission_permille = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.starref_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.starref_amount = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            this.paid_messages = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.premium_gift_months = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8388608)) {
            this.ads_proceeds_from_date = inputSerializedData.readInt32(z);
            this.ads_proceeds_to_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            this.story_id = inputSerializedData.readInt32(z);
        }
        aci.a(this);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1093423351);
        int flag = TLObject.setFlag(this.flags, 8, this.refund);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.pending);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.failed);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 262144, this.stargift_upgrade);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 2097152, this.business_transfer);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 4194304, this.stargift_resale);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 16777216, this.posts_search);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 33554432, this.stargift_prepaid_upgrade);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 67108864, this.stargift_drop_original_details);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 134217728, this.phonegroup_message);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 268435456, this.stargift_auction_bid);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 536870912, this.offer);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 4096, this.subscription);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 32768, this.floodskip);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, 524288, this.paid_message);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, 1048576, this.premium_gift);
        this.flags = flag18;
        outputSerializedData.writeInt32(flag18);
        outputSerializedData.writeString(this.id);
        this.amount.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.transaction_date);
            outputSerializedData.writeString(this.transaction_url);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeByteArray(this.bot_payload);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt32(this.msg_id);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            Vector.serialize(outputSerializedData, this.extended_media);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            outputSerializedData.writeInt32(this.subscription_period);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            outputSerializedData.writeInt32(this.giveaway_post_id);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.stargift.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.floodskip_number);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeInt32(this.starref_commission_permille);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.starref_peer.serializeToStream(outputSerializedData);
            this.starref_amount.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            outputSerializedData.writeInt32(this.paid_messages);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            outputSerializedData.writeInt32(this.premium_gift_months);
        }
        if (TLObject.hasFlag(this.flags, 8388608)) {
            outputSerializedData.writeInt32(this.ads_proceeds_from_date);
            outputSerializedData.writeInt32(this.ads_proceeds_to_date);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            outputSerializedData.writeInt32(this.story_id);
        }
    }
}
