package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class s5c extends n5c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-257);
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
    }
}
