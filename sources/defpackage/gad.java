package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class gad extends fad {
    public int hash;
    public ArrayList<dqb> reactions;

    @Override
    public final String getName() {
        return "messages.availableReactions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.reactions = Vector.deserialize(inputSerializedData, new y6d((byte) 20), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1989032621);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
