package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class dnd extends cnd {
    public long hash;
    public ArrayList<szc> sets;

    @Override
    public final String getName() {
        return "messages.foundStickerSets";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.sets = Vector.deserialize(inputSerializedData, new mid((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1963942446);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
