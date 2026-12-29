package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d9c extends y8c {
    @Override
    public final String getName() {
        return "inputPrivacyValueAllowContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(218751099);
    }
}
