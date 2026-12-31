package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class hvb extends evb {
    public final byte a;

    public hvb(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.unread_poll_votes_count = 0;
                return;
            default:
                this.unread_poll_votes_count = 0;
                return;
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-225);
                this.flags = readInt32;
                this.pinned = TLObject.hasFlag(readInt32, 4);
                this.unread_mark = TLObject.hasFlag(this.flags, 8);
                this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.top_message = inputSerializedData.readInt32(z);
                this.read_inbox_max_id = inputSerializedData.readInt32(z);
                this.read_outbox_max_id = inputSerializedData.readInt32(z);
                this.unread_count = inputSerializedData.readInt32(z);
                this.unread_mentions_count = inputSerializedData.readInt32(z);
                this.unread_reactions_count = inputSerializedData.readInt32(z);
                this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.pts = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.draft = svb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.folder_id = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            default:
                int readInt322 = inputSerializedData.readInt32(z) & (-129);
                this.flags = readInt322;
                this.pinned = TLObject.hasFlag(readInt322, 4);
                this.unread_mark = TLObject.hasFlag(this.flags, 8);
                this.view_forum_as_messages = TLObject.hasFlag(this.flags, 64);
                this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.top_message = inputSerializedData.readInt32(z);
                this.read_inbox_max_id = inputSerializedData.readInt32(z);
                this.read_outbox_max_id = inputSerializedData.readInt32(z);
                this.unread_count = inputSerializedData.readInt32(z);
                this.unread_mentions_count = inputSerializedData.readInt32(z);
                this.unread_reactions_count = inputSerializedData.readInt32(z);
                this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.pts = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.draft = svb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.folder_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.ttl_period = inputSerializedData.readInt32(z);
                    return;
                }
                return;
        }
    }
}
