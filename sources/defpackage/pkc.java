package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class pkc extends nkc {
    @Override
    public final String getName() {
        return "passwordKdfAlgoUnknown";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-732254058);
    }
}
