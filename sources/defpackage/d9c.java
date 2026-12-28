package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d9c extends b9c {
    @Override
    public final String getName() {
        return "inputUserEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1182234929);
    }
}
