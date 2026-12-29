package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class bfc extends aec {
    @Override
    public final String getName() {
        return "messageActionEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1230047312);
    }
}
