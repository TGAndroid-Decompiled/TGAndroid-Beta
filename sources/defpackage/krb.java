package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class krb extends mqb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = (inputSerializedData.readInt32(z) & (-2139092993)) | 8388608;
        this.flags = readInt32;
        this.can_view_participants = TLObject.hasFlag(readInt32, 8);
        this.can_set_username = TLObject.hasFlag(this.flags, 64);
        this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
        this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
        this.id = inputSerializedData.readInt32(z);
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
        this.read_inbox_max_id = inputSerializedData.readInt32(z);
        this.read_outbox_max_id = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
        this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            this.migrated_from_max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.available_min_id = inputSerializedData.readInt32(z);
        }
    }
}
