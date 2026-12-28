package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class udc extends ibc {
    @Override
    public final String getName() {
        return "messageActionScreenshotTaken";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1200788123);
    }
}
