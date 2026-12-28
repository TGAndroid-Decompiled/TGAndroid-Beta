package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class lkc extends kkc {
    @Override
    public final String getName() {
        return "privacyValueAllowAll";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1698855810);
    }
}
