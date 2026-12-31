package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class pic extends thc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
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
        int readInt322 = inputSerializedData.readInt32(z) & (-49153);
        this.flags2 = readInt322;
        this.offline = TLObject.hasFlag(readInt322, 2);
        this.video_processing_pending = TLObject.hasFlag(this.flags2, 16);
        this.paid_suggested_post_stars = TLObject.hasFlag(this.flags2, 256);
        this.paid_suggested_post_ton = TLObject.hasFlag(this.flags2, 512);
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
}
