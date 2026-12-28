package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class pvb extends wub {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_view_participants = TLObject.hasFlag(readInt32, 8);
        this.can_set_username = TLObject.hasFlag(this.flags, 64);
        this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
        this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
        this.can_set_location = TLObject.hasFlag(this.flags, 65536);
        this.has_scheduled = TLObject.hasFlag(this.flags, 524288);
        this.can_view_stats = TLObject.hasFlag(this.flags, 1048576);
        this.blocked = TLObject.hasFlag(this.flags, 4194304);
        int readInt322 = inputSerializedData.readInt32(z) & (-33554433);
        this.flags2 = readInt322;
        this.can_delete_channel = TLObject.hasFlag(readInt322, 1);
        this.antispam = TLObject.hasFlag(this.flags2, 2);
        this.participants_hidden = TLObject.hasFlag(this.flags2, 4);
        this.translations_disabled = TLObject.hasFlag(this.flags2, 8);
        this.stories_pinned_available = TLObject.hasFlag(this.flags2, 32);
        this.view_forum_as_messages = TLObject.hasFlag(this.flags2, 64);
        this.restricted_sponsored = TLObject.hasFlag(this.flags2, 2048);
        this.can_view_revenue = TLObject.hasFlag(this.flags2, 4096);
        this.paid_media_allowed = TLObject.hasFlag(this.flags2, 16384);
        this.can_view_stars_revenue = TLObject.hasFlag(this.flags2, 32768);
        this.paid_reactions_available = TLObject.hasFlag(this.flags2, 65536);
        this.stargifts_available = TLObject.hasFlag(this.flags2, 524288);
        this.paid_messages_available = TLObject.hasFlag(this.flags2, 1048576);
        this.has_welcome_messages = TLObject.hasFlag(this.flags2, 16777216);
        this.id = inputSerializedData.readInt64(z);
        this.about = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.participants_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.admins_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.kicked_count = inputSerializedData.readInt32(z);
            this.banned_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.online_count = inputSerializedData.readInt32(z);
        }
        this.read_inbox_max_id = inputSerializedData.readInt32(z);
        this.read_outbox_max_id = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
        this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = hic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8388608)) {
            this.exported_invite = xzb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.bot_info = Vector.deserialize(inputSerializedData, new wbe((byte) 3), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.migrated_from_chat_id = inputSerializedData.readInt64(z);
            this.migrated_from_max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.stickerset = TLRPC.StickerSet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.available_min_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.linked_chat_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.location = iub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.slowmode_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.slowmode_next_send_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.stats_dc = inputSerializedData.readInt32(z);
        }
        this.pts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2097152)) {
            this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.pending_suggestions = Vector.deserializeString(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 67108864)) {
            this.groupcall_default_join_as = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 134217728)) {
            this.theme_emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 268435456)) {
            this.requests_pending = inputSerializedData.readInt32(z);
            this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 536870912)) {
            this.default_send_as = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            this.available_reactions = qwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 8192)) {
            this.reactions_limit = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories = nic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.wallpaper = s1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.boosts_applied = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.boosts_unrestrict = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.emojiset = TLRPC.StickerSet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.bot_verification = orb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stargifts_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2097152)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 4194304)) {
            this.main_tab = xkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 8388608)) {
            this.guard_bot_id = inputSerializedData.readInt64(z);
        }
    }
}
