package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class inc extends cnc {
    @Override
    public final String getName() {
        return "privacyValueAllowPremium";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-320241333);
    }
}
