package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jwc extends rvc {
    public long channel_id;
    private int flags;
    public TLRPC.Message last_message;
    public int last_msg_date;
    public int last_msg_id;
    public int pts;
    public int read_inbox_max_id;
    public int read_outbox_max_id;

    @Override
    public final String getName() {
        return "updateChannelTooLong";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.pts = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.last_msg_id = inputSerializedData.readInt32(z);
            this.last_msg_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.last_message = TLRPC.Message.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1423884917);
        int i = this.flags;
        if (this.last_message != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.channel_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.pts);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.last_msg_id);
            outputSerializedData.writeInt32(this.last_msg_date);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.last_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
        }
    }
}
