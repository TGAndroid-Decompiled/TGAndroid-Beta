package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class dld extends cld {
    public int hash;

    @Override
    public final String getName() {
        return "messages.availableEffects";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.effects = Vector.deserialize(inputSerializedData, new mid((byte) 12), z);
        this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1109696146);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.effects);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
