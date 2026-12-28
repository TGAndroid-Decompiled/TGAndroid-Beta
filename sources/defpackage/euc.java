package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class euc extends zsc {
    @Override
    public final String getName() {
        return "updateContactsReset";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1887741886);
    }
}
