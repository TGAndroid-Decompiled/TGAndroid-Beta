package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class glc extends wjc {
    public int flags;
    public ArrayList<emc> items = new ArrayList<>();
    public boolean reversed;
    public int start;
    public String type;

    @Override
    public final String getName() {
        return "pageBlockOrderedList";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.reversed = TLObject.hasFlag(readInt32, 4);
        this.items = Vector.deserialize(inputSerializedData, new zgc((byte) 3), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.start = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.type = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(534181569);
        int flag = TLObject.setFlag(this.flags, 4, this.reversed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.items);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.start);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.type);
        }
    }
}
