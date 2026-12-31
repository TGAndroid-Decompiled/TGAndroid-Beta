package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ijd extends hjd {
    public u8c config;
    public int hash;

    @Override
    public final String getName() {
        return "help.appConfig";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.config = u8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-585598930);
        outputSerializedData.writeInt32(this.hash);
        this.config.serializeToStream(outputSerializedData);
    }
}
