package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class nnc extends cnc {
    @Override
    public final String getName() {
        return "privacyValueDisallowContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-125240806);
    }
}
