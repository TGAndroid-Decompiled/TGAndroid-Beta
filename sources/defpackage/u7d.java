package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class u7d extends t7d {
    @Override
    public final String getName() {
        return "ephemeral.welcomeMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.messages = Vector.deserialize(inputSerializedData, new j57((byte) 29), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(273664114);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.messages);
    }
}
