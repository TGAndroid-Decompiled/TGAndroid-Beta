package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mvb extends jvb {
    @Override
    public final String getName() {
        return "documentAttributeFilename";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.file_name = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(358154344);
        outputSerializedData.writeString(this.file_name);
    }
}
