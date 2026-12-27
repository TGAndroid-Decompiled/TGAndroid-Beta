package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ncc extends x9c {
    public v5c difference;

    @Override
    public final String getName() {
        return "updateLangPack";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.difference = v5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1442983757);
        this.difference.serializeToStream(outputSerializedData);
    }
}
