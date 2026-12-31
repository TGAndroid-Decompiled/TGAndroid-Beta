package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class mkc extends wjc {
    public ArrayList<wjc> blocks = new ArrayList<>();
    private int flags;
    public boolean open;
    public urc title;

    @Override
    public final String getName() {
        return "pageBlockDetails";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.open = TLObject.hasFlag(readInt32, 1);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        this.title = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1987480557);
        int flag = TLObject.setFlag(this.flags, 1, this.open);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.blocks);
        this.title.serializeToStream(outputSerializedData);
    }
}
