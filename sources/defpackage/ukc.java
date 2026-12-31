package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ukc extends wjc {
    public ArrayList<wjc> blocks;
    private int flags;
    public String id;
    public boolean no_animate;

    @Override
    public final String getName() {
        return "pageBlockGroup";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.no_animate = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.id = inputSerializedData.readString(z);
        }
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(864221827);
        int flag = TLObject.setFlag(this.flags, 2, this.no_animate);
        this.flags = flag;
        if (this.id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.id);
        }
        Vector.serialize(outputSerializedData, this.blocks);
    }
}
