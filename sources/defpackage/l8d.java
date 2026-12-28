package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class l8d extends k8d {
    public y9c config;
    public int hash;

    @Override
    public final String getName() {
        return "help.appConfig";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.config = y9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-585598930);
        outputSerializedData.writeInt32(this.hash);
        this.config.serializeToStream(outputSerializedData);
    }
}
