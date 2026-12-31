package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class ekc extends wjc {
    public ArrayList<wjc> blocks = new ArrayList<>();
    public urc caption_text;
    public boolean collapsed;
    int flags;

    @Override
    public final String getName() {
        return "pageBlockBlockquoteBlocks";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.collapsed = TLObject.hasFlag(readInt32, 1);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        this.caption_text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(638843030);
        int flag = TLObject.setFlag(this.flags, 1, this.collapsed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.blocks);
        this.caption_text.serializeToStream(outputSerializedData);
    }
}
