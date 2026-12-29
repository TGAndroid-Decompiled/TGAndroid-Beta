package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class lad extends jad {
    @Override
    public final String getName() {
        return "contacts.topPeersDisabled";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1255369827);
    }
}
