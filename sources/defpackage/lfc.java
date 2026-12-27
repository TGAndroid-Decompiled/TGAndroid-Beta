package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class lfc extends x9c {
    public TLRPC.TL_theme theme;

    @Override
    public final String getName() {
        return "updateTheme";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.theme = TLRPC.Theme.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2112423005);
        this.theme.serializeToStream(outputSerializedData);
    }
}
