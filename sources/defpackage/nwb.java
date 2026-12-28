package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class nwb extends lwb {
    public static final int constructor = -2023500831;
    public int flags;

    @Override
    public String getName() {
        return "chatParticipantsForbidden";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.chat_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.self_participant = TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2023500831);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.chat_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.self_participant.serializeToStream(outputSerializedData);
        }
    }
}
