package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
public class ihc extends hhc {
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    int flags;

    @Override
    public final String getName() {
        return "pageListItemBlocks";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.checkbox = TLObject.hasFlag(readInt32, 1);
        this.checked = TLObject.hasFlag(this.flags, 2);
        this.blocks = Vector.deserialize(inputSerializedData, new vce((byte) 2), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1674209194);
        int flag = TLObject.setFlag(this.flags, 1, this.checkbox);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.checked);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.blocks);
    }
}
