package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class n2c extends l2c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-24577);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 1);
        this.welcome = TLObject.hasFlag(this.flags, 32);
        this.invert_media = TLObject.hasFlag(this.flags, 128);
        this.noforwards = TLObject.hasFlag(this.flags, 4096);
        this.id = inputSerializedData.readInt32(z);
        this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.receiver_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_to = TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.rich_message = qoc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.chat_instance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.anchor_msg_id = inputSerializedData.readInt32(z);
        }
    }
}
