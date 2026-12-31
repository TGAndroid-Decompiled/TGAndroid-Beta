package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class n5c extends l5c {
    public byte[] poll_option;
    public int todo_item_id;
    public int top_msg_id;

    @Override
    public final String getName() {
        return "inputReplyToMessage";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.reply_to_msg_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_peer_id = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.quote_text = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.quote_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.quote_offset = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.monoforum_peer_id = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.todo_item_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.poll_option = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.quote_rich = Vector.deserialize(inputSerializedData, new gp9((byte) 0), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(1975627120);
        int i = this.flags;
        boolean z3 = false;
        if (this.monoforum_peer_id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 32, z);
        this.flags = flag;
        if (this.poll_option != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 128, z2);
        this.flags = flag2;
        if (this.quote_rich != null) {
            z3 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 256, z3);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.reply_to_msg_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.quote_text);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.quote_entities);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.quote_offset);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.monoforum_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.todo_item_id);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeByteArray(this.poll_option);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            Vector.serialize(outputSerializedData, this.quote_rich);
        }
    }
}
