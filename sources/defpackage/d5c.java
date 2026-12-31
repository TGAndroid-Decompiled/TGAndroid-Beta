package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d5c extends z4c {
    @Override
    public final String getName() {
        return "inputPrivacyValueAllowCloseFriends";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(793067081);
    }
}
