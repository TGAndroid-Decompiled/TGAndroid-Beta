package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class e1d extends y0d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.self = TLObject.hasFlag(readInt32, 1024);
        this.contact = TLObject.hasFlag(this.flags, 2048);
        this.mutual_contact = TLObject.hasFlag(this.flags, 4096);
        this.deleted = TLObject.hasFlag(this.flags, 8192);
        this.bot = TLObject.hasFlag(this.flags, 16384);
        this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
        this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
        this.verified = TLObject.hasFlag(this.flags, 131072);
        this.restricted = TLObject.hasFlag(this.flags, 262144);
        this.min = TLObject.hasFlag(this.flags, 1048576);
        this.bot_inline_geo = TLObject.hasFlag(this.flags, 2097152);
        this.support = TLObject.hasFlag(this.flags, 8388608);
        this.scam = TLObject.hasFlag(this.flags, 16777216);
        this.apply_min_photo = TLObject.hasFlag(this.flags, 33554432);
        this.fake = TLObject.hasFlag(this.flags, 67108864);
        this.bot_attach_menu = TLObject.hasFlag(this.flags, 134217728);
        this.premium = TLObject.hasFlag(this.flags, 268435456);
        this.attach_menu_enabled = TLObject.hasFlag(this.flags, 536870912);
        int readInt322 = inputSerializedData.readInt32(z) & (-8388413);
        this.flags2 = readInt322;
        this.bot_can_edit = TLObject.hasFlag(readInt322, 2);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.first_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.last_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.username = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.phone = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo = TLRPC.UserProfilePhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.status = n0d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.bot_info_version = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new wbe((byte) 4), z);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            this.bot_inline_placeholder = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.lang_code = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            this.emoji_status = TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.usernames = Vector.deserialize(inputSerializedData, new wbe((byte) 5), z);
        }
    }
}
