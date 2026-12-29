package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class c9c extends y8c {
    @Override
    public final String getName() {
        return "inputPrivacyValueAllowCloseFriends";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(793067081);
    }
}
