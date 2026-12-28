package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
public class nhc extends mhc {
    public static final int constructor = -1879910928;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public String type;

    @Override
    public String getName() {
        return "pageListOrderedItemBlocks";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.checkbox = TLObject.hasFlag(readInt32, 1);
        this.checked = TLObject.hasFlag(this.flags, 2);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.num = inputSerializedData.readString(z);
        }
        this.blocks = Vector.deserialize(inputSerializedData, new vce((byte) 2), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.value = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.type = inputSerializedData.readString(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1879910928);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.checkbox);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.checked);
        this.flags = flag2;
        if (this.num != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        if (this.type == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 16, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.num);
        }
        Vector.serialize(outputSerializedData, this.blocks);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.value);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.type);
        }
    }
}
