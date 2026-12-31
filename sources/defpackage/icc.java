package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class icc extends gac {
    @Override
    public final String getName() {
        return "messageActionNoPaidMessagesTokenUsed";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1043140154);
    }
}
