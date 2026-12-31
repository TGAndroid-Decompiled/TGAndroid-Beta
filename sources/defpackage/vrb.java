package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class vrb extends lrb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-3145729);
        this.flags = readInt32;
        this.can_set_username = TLObject.hasFlag(readInt32, 128);
        this.has_scheduled = TLObject.hasFlag(this.flags, 256);
        this.translations_disabled = TLObject.hasFlag(this.flags, 524288);
        this.id = inputSerializedData.readInt64(z);
        this.about = inputSerializedData.readString(z);
        this.participants = rsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.groupcall_default_join_as = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.theme_emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.requests_pending = inputSerializedData.readInt32(z);
            this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.available_reactions = zsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
