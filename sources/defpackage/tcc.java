package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tcc extends x9c {
    private int flags;
    public int msg_id;
    public TLRPC.Peer peer;
    public TLRPC.Poll poll;
    public long poll_id;
    public TLRPC.PollResults results;
    public int top_msg_id;

    @Override
    public final String getName() {
        return "updateMessagePoll";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 2)) {
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        this.poll_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.poll = TLRPC.Poll.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.results = TLRPC.PollResults.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-699641301);
        int i = this.flags;
        if (this.poll != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        outputSerializedData.writeInt64(this.poll_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.poll.serializeToStream(outputSerializedData);
        }
        this.results.serializeToStream(outputSerializedData);
    }
}
