package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class thc extends fac {
    public static final int constructor = -117332866;

    @Override
    public String getName() {
        return "message";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 2);
        this.mentioned = TLObject.hasFlag(this.flags, 16);
        this.media_unread = TLObject.hasFlag(this.flags, 32);
        this.silent = TLObject.hasFlag(this.flags, 8192);
        this.post = TLObject.hasFlag(this.flags, 16384);
        this.from_scheduled = TLObject.hasFlag(this.flags, 262144);
        this.legacy = TLObject.hasFlag(this.flags, 524288);
        this.edit_hide = TLObject.hasFlag(this.flags, 2097152);
        this.pinned = TLObject.hasFlag(this.flags, 16777216);
        this.noforwards = TLObject.hasFlag(this.flags, 67108864);
        this.invert_media = TLObject.hasFlag(this.flags, 134217728);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.offline = TLObject.hasFlag(readInt322, 2);
        this.video_processing_pending = TLObject.hasFlag(this.flags2, 16);
        this.paid_suggested_post_stars = TLObject.hasFlag(this.flags2, 256);
        this.paid_suggested_post_ton = TLObject.hasFlag(this.flags2, 512);
        this.transcribed = TLObject.hasFlag(this.flags2, 16384);
        this.id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 536870912)) {
            this.from_boosts_applied = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 4096)) {
            this.from_rank = inputSerializedData.readString(z);
        }
        this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 268435456)) {
            this.saved_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.via_bot_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.via_business_bot_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 524288)) {
            this.guestchat_via_from = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to = ihc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.transcription_timestamps = Vector.deserialize(inputSerializedData, new nkb((byte) 3), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.views = inputSerializedData.readInt32(z);
            this.forwards = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8388608)) {
            this.replies = fhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.edit_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.post_author = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.grouped_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.reactions = ygc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new une((byte) 4), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            this.quick_reply_shortcut_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.effect = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.factcheck = uxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.report_delivery_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            this.paid_message_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.suggested_post = b1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.schedule_repeat_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.summary_from_language = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags2, 8192)) {
            this.rich_message = trc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        kvd.a(this);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        outputSerializedData.writeInt32(-117332866);
        int flag = TLObject.setFlag(this.flags, 2, this.out);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8192, this.silent);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16384, this.post);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 262144, this.from_scheduled);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 524288, this.legacy);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 2097152, this.edit_hide);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 16777216, this.pinned);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 67108864, this.noforwards);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 134217728, this.invert_media);
        this.flags = flag11;
        outputSerializedData.writeInt32(flag11);
        int flag12 = TLObject.setFlag(this.flags2, 2, this.offline);
        this.flags2 = flag12;
        int flag13 = TLObject.setFlag(flag12, 16, this.video_processing_pending);
        this.flags2 = flag13;
        int flag14 = TLObject.setFlag(flag13, 256, this.paid_suggested_post_stars);
        this.flags2 = flag14;
        int flag15 = TLObject.setFlag(flag14, 512, this.paid_suggested_post_ton);
        this.flags2 = flag15;
        int flag16 = TLObject.setFlag(flag15, 16384, this.transcribed);
        this.flags2 = flag16;
        boolean z5 = false;
        if (this.from_rank != null) {
            z = true;
        } else {
            z = false;
        }
        int flag17 = TLObject.setFlag(flag16, 4096, z);
        this.flags2 = flag17;
        if (this.guestchat_via_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag18 = TLObject.setFlag(flag17, 524288, z2);
        this.flags2 = flag18;
        if (this.transcription_timestamps != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag19 = TLObject.setFlag(flag18, 32768, z3);
        this.flags2 = flag19;
        if (this.suggested_post != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag20 = TLObject.setFlag(flag19, 128, z4);
        this.flags2 = flag20;
        if (this.rich_message != null) {
            z5 = true;
        }
        int flag21 = TLObject.setFlag(flag20, 8192, z5);
        this.flags2 = flag21;
        outputSerializedData.writeInt32(flag21);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 536870912)) {
            outputSerializedData.writeInt32(this.from_boosts_applied);
        }
        if (TLObject.hasFlag(this.flags2, 4096)) {
            outputSerializedData.writeString(this.from_rank);
        }
        this.peer_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 268435456)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt64(this.via_bot_id);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            outputSerializedData.writeInt64(this.via_business_bot_id);
        }
        if (TLObject.hasFlag(this.flags2, 524288)) {
            this.guestchat_via_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags2, 32768)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.views);
            outputSerializedData.writeInt32(this.forwards);
        }
        if (TLObject.hasFlag(this.flags, 8388608)) {
            this.replies.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.edit_date);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.post_author);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt64(this.grouped_id);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.reactions.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            Vector.serialize(outputSerializedData, this.restriction_reason);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            outputSerializedData.writeInt32(this.quick_reply_shortcut_id);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            outputSerializedData.writeInt64(this.effect);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.factcheck.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            outputSerializedData.writeInt32(this.report_delivery_until_date);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            outputSerializedData.writeInt64(this.paid_message_stars);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            outputSerializedData.writeInt32(this.schedule_repeat_period);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            outputSerializedData.writeString(this.summary_from_language);
        }
        if (TLObject.hasFlag(this.flags2, 8192)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
        kvd.c(this, outputSerializedData);
    }
}
