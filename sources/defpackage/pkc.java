package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class pkc extends kkc {
    @Override
    public final String getName() {
        return "privacyValueAllowContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-123988);
    }
}
