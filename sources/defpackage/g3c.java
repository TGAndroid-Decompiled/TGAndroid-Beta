package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class g3c extends d3c {
    public ArrayList<TLRPC.Message> messages;

    @Override
    public final String getName() {
        return "feedItemMessageGroup";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.messages = Vector.deserialize(inputSerializedData, new ald((byte) 14), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1697598577);
        Vector.serialize(outputSerializedData, this.messages);
    }
}
