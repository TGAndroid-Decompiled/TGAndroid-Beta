package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class plc extends TLObject {
    public ArrayList<TLRPC.DialogFilter> filters;
    private int flags;
    public boolean tags_enabled;

    @Override
    public final String getName() {
        return "messages.dialogFilters";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.tags_enabled = TLObject.hasFlag(readInt32, 1);
        this.filters = Vector.deserialize(inputSerializedData, new fjc((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(718878489);
        int flag = TLObject.setFlag(this.flags, 1, this.tags_enabled);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.filters);
    }
}
