package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class iad extends gad {
    @Override
    public final String getName() {
        return "contacts.sponsoredPeersEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-365775695);
    }
}
