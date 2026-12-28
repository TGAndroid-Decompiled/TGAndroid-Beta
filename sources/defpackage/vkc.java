package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vkc extends kkc {
    @Override
    public final String getName() {
        return "privacyValueDisallowContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-125240806);
    }
}
