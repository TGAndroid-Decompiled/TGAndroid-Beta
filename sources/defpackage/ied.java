package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class ied extends hed {
    public ArrayList<r1c> groups;
    public int hash;

    @Override
    public final String getName() {
        return "messages.emojiGroups";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.groups = Vector.deserialize(inputSerializedData, new u9d((byte) 25), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2011186869);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.groups);
    }
}
