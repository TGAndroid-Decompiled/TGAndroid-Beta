package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class p6c extends n6c {
    @Override
    public final String getName() {
        return "passwordKdfAlgoUnknown";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-732254058);
    }
}
