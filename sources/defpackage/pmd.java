package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class pmd extends omd {
    public ArrayList<gwb> groups;
    public int hash;

    @Override
    public final String getName() {
        return "messages.emojiGroups";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.groups = Vector.deserialize(inputSerializedData, new mid((byte) 20), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2011186869);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.groups);
    }
}
