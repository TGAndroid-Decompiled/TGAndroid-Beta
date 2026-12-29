package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class lzb extends fzb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.left = TLObject.hasFlag(this.flags, 4);
        this.broadcast = TLObject.hasFlag(this.flags, 32);
        this.verified = TLObject.hasFlag(this.flags, 128);
        this.megagroup = TLObject.hasFlag(this.flags, 256);
        this.restricted = TLObject.hasFlag(this.flags, 512);
        this.signatures = TLObject.hasFlag(this.flags, 2048);
        this.min = TLObject.hasFlag(this.flags, 4096);
        this.scam = TLObject.hasFlag(this.flags, 524288);
        this.has_link = TLObject.hasFlag(this.flags, 1048576);
        this.has_geo = TLObject.hasFlag(this.flags, 2097152);
        this.slowmode_enabled = TLObject.hasFlag(this.flags, 4194304);
        this.call_active = TLObject.hasFlag(this.flags, 8388608);
        this.call_not_empty = TLObject.hasFlag(this.flags, 16777216);
        this.fake = TLObject.hasFlag(this.flags, 33554432);
        this.gigagroup = TLObject.hasFlag(this.flags, 67108864);
        this.noforwards = TLObject.hasFlag(this.flags, 134217728);
        this.join_to_send = TLObject.hasFlag(this.flags, 268435456);
        this.join_request = TLObject.hasFlag(this.flags, 536870912);
        this.forum = TLObject.hasFlag(this.flags, 1073741824);
        int readInt322 = inputSerializedData.readInt32(z) & (-14680065);
        this.flags2 = readInt322;
        this.stories_hidden = TLObject.hasFlag(readInt322, 2);
        this.stories_hidden_min = TLObject.hasFlag(this.flags2, 4);
        this.stories_unavailable = TLObject.hasFlag(this.flags2, 8);
        this.signature_profiles = TLObject.hasFlag(this.flags2, 4096);
        this.autotranslation = TLObject.hasFlag(this.flags2, 32768);
        this.broadcast_messages_allowed = TLObject.hasFlag(this.flags2, 65536);
        this.monoforum = TLObject.hasFlag(this.flags2, 131072);
        this.forum_tabs = TLObject.hasFlag(this.flags2, 524288);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 64)) {
            this.username = inputSerializedData.readString(z);
        }
        this.photo = TLRPC.ChatPhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new nfe((byte) 3), z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.participants_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.usernames = Vector.deserialize(inputSerializedData, new nfe((byte) 4), z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories_max_id = doc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.profile_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.emoji_status = TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.level = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.subscription_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 8192)) {
            this.bot_verification_icon = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 16384)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.linked_monoforum_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 1048576)) {
            this.linked_community_id = inputSerializedData.readInt64(z);
        }
    }
}
