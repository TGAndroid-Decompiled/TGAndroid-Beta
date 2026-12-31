package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class cqc extends ypc {
    @Override
    public final String getName() {
        return "privacyValueAllowCloseFriends";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-135735141);
    }
}
