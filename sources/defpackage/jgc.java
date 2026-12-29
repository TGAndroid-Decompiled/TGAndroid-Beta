package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class jgc extends aec {
    public TLRPC.PollAnswer answer;

    @Override
    public final String getName() {
        return "messageActionPollDeleteAnswer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.answer = TLRPC.PollAnswer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(966161628);
        this.answer.serializeToStream(outputSerializedData);
    }
}
