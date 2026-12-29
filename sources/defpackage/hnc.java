package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class hnc extends cnc {
    @Override
    public final String getName() {
        return "privacyValueAllowContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-123988);
    }
}
