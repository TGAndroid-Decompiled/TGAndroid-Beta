package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class fbd extends ebd {
    public pcc config;
    public int hash;

    @Override
    public final String getName() {
        return "help.appConfig";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.config = pcc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-585598930);
        outputSerializedData.writeInt32(this.hash);
        this.config.serializeToStream(outputSerializedData);
    }
}
