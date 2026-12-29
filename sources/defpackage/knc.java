package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class knc extends cnc {
    @Override
    public final String getName() {
        return "privacyValueDisallowAll";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1955338397);
    }
}
