package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class eid extends cid {
    @Override
    public final String getName() {
        return "contacts.contactsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1219778094);
    }
}
