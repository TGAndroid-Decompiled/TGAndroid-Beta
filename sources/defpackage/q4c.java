package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class q4c extends h4c {
    @Override
    public final String getName() {
        return "inputPeerSelf";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2107670217);
    }
}
