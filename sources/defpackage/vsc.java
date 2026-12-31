package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vsc extends urc {
    @Override
    public final String getName() {
        return "textSubscript";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-311786236);
        this.text.serializeToStream(outputSerializedData);
    }
}
