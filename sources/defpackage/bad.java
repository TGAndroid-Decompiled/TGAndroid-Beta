package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class bad extends TLObject {
    public int count;
    public ArrayList<rrc> sets;

    @Override
    public final String getName() {
        return "messages.archivedStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.sets = Vector.deserialize(inputSerializedData, new y6d((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1338747336);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
