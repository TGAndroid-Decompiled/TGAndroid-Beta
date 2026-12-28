package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class o0d extends n0d {
    @Override
    public final String getName() {
        return "userStatusEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(164646985);
    }
}
