package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class r7d extends p7d {
    @Override
    public final String getName() {
        return "contacts.topPeersDisabled";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1255369827);
    }
}
