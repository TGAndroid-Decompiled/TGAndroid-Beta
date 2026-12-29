package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ubc extends sbc {
    @Override
    public final String getName() {
        return "inputUserEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1182234929);
    }
}
