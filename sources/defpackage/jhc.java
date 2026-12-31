package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class jhc extends ihc {
    public static final int constructor = -575296651;

    @Override
    public String getName() {
        return "messageReplyHeader";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
        this.forum_topic = TLObject.hasFlag(this.flags, 8);
        this.quote = TLObject.hasFlag(this.flags, 512);
        this.reply_to_ephemeral = TLObject.hasFlag(this.flags, 8192);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.reply_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.reply_media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_top_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.quote_text = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.quote_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.quote_offset = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.todo_item_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.poll_option = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.quote_rich = Vector.deserialize(inputSerializedData, new gp9((byte) 0), z);
        }
        kp9.f(this);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-575296651);
        int flag = TLObject.setFlag(this.flags, 4, this.reply_to_scheduled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.forum_topic);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 512, this.quote);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8192, this.reply_to_ephemeral);
        this.flags = flag4;
        boolean z2 = false;
        if (this.poll_option != null) {
            z = true;
        } else {
            z = false;
        }
        int flag5 = TLObject.setFlag(flag4, 4096, z);
        this.flags = flag5;
        if (this.quote_rich != null) {
            z2 = true;
        }
        int flag6 = TLObject.setFlag(flag5, 16384, z2);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.reply_to_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.reply_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.reply_media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.reply_to_top_id);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.quote_text);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.quote_entities);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.quote_offset);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.todo_item_id);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            outputSerializedData.writeByteArray(this.poll_option);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            Vector.serialize(outputSerializedData, this.quote_rich);
        }
    }
}
