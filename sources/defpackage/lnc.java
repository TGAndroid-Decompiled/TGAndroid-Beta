package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class lnc extends cnc {
    @Override
    public final String getName() {
        return "privacyValueDisallowBots";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-156895185);
    }
}
