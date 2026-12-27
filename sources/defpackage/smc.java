package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class smc extends qmc {
    @Override
    public final String getName() {
        return "messages.quickRepliesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1603398491);
    }
}
