package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class arc extends lqc {
    @Override
    public final String getName() {
        return "sendMessageTypingAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(381645902);
    }
}
