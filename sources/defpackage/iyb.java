package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class iyb extends gyb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.my = TLObject.hasFlag(readInt32, 2);
        this.closed = TLObject.hasFlag(this.flags, 4);
        this.pinned = TLObject.hasFlag(this.flags, 8);
        this.isShort = TLObject.hasFlag(this.flags, 32);
        this.hidden = TLObject.hasFlag(this.flags, 64);
        this.title_missing = TLObject.hasFlag(this.flags, 128);
        this.id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.title = inputSerializedData.readString(z);
        this.icon_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon_emoji_id = inputSerializedData.readInt64(z);
        }
        this.top_message = inputSerializedData.readInt32(z);
        this.read_inbox_max_id = inputSerializedData.readInt32(z);
        this.read_outbox_max_id = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
        this.unread_mentions_count = inputSerializedData.readInt32(z);
        this.unread_reactions_count = inputSerializedData.readInt32(z);
        this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.draft = svb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
