package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ucc extends gac {
    public toc answer;

    @Override
    public final String getName() {
        return "messageActionPollDeleteAnswer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.answer = toc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(966161628);
        this.answer.serializeToStream(outputSerializedData);
    }
}
