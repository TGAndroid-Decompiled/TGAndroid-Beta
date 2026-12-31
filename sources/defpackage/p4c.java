package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class p4c extends h4c {
    @Override
    public final String getName() {
        return "inputPeerEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2134579434);
    }
}
