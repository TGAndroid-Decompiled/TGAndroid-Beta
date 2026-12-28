package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class kgc extends agc {
    @Override
    public final String getName() {
        return "inputMessagesFilterUrl";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2129714567);
    }
}
