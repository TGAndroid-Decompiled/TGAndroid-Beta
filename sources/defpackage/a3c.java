package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class a3c extends v2c {
    @Override
    public final String getName() {
        return "inputMediaEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1771768449);
    }
}
