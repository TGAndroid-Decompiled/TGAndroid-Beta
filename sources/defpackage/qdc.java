package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class qdc extends ibc {
    public TLRPC.PollAnswer answer;

    @Override
    public final String getName() {
        return "messageActionPollAppendAnswer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.answer = TLRPC.PollAnswer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1650340500);
        this.answer.serializeToStream(outputSerializedData);
    }
}
