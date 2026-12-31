package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class e5c extends z4c {
    @Override
    public final String getName() {
        return "inputPrivacyValueAllowContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(218751099);
    }
}
