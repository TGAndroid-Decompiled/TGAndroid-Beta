package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class fod extends eod {
    public long hash;
    public ArrayList<qqc> reactions;

    @Override
    public final String getName() {
        return "messages.reactions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.reactions = Vector.deserialize(inputSerializedData, new nkb((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-352454890);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
