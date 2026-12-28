package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class gzc extends ezc {
    @Override
    public final String getName() {
        return "updateShortChatMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 2);
        this.mentioned = TLObject.hasFlag(this.flags, 16);
        this.media_unread = TLObject.hasFlag(this.flags, 32);
        this.silent = TLObject.hasFlag(this.flags, 8192);
        this.id = inputSerializedData.readInt32(z);
        this.from_id = inputSerializedData.readInt64(z);
        this.chat_id = inputSerializedData.readInt64(z);
        this.message = inputSerializedData.readString(z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from = hfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.via_bot_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to = TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1299050149);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt64(this.from_id);
        outputSerializedData.writeInt64(this.chat_id);
        outputSerializedData.writeString(this.message);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt64(this.via_bot_id);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
    }
}
