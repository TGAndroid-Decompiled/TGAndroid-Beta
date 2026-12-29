package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class tlc extends plc {
    @Override
    public final String getName() {
        return "phoneCallDiscardReasonMissed";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2048646399);
    }
}
