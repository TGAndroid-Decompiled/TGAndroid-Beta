package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class p7d extends a2d {
    public c1d theme;

    @Override
    public final String getName() {
        return "updateTheme";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.theme = c1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2112423005);
        this.theme.serializeToStream(outputSerializedData);
    }
}
