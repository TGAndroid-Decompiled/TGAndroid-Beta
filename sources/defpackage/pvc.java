package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class pvc extends zsc {
    public nac difference;

    @Override
    public final String getName() {
        return "updateLangPack";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.difference = nac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1442983757);
        this.difference.serializeToStream(outputSerializedData);
    }
}
