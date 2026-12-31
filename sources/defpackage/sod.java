package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class sod extends rod {
    public ArrayList<dtc> tags = new ArrayList<>();

    @Override
    public final String getName() {
        return "messages.savedReactionTags";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tags = Vector.deserialize(inputSerializedData, new mid((byte) 25), z);
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(844731658);
        Vector.serialize(outputSerializedData, this.tags);
        outputSerializedData.writeInt64(this.hash);
    }
}
