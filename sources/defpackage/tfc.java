package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tfc extends x9c {
    public TLRPC.SendMessageAction action;
    private int flags;
    public int top_msg_id;
    public long user_id;

    @Override
    public final String getName() {
        return "updateUserTyping";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.user_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        this.action = TLRPC.SendMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(706199388);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.user_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        this.action.serializeToStream(outputSerializedData);
    }
}
