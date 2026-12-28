package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class igc extends agc {
    @Override
    public final String getName() {
        return "inputMessagesFilterPoll";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-97793782);
    }
}
