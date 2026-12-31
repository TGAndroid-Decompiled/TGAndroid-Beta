package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class d6d extends a2d {
    public ArrayList<pqc> quick_replies;

    @Override
    public final String getName() {
        return "updateQuickReplies";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.quick_replies = Vector.deserialize(inputSerializedData, new zgc((byte) 25), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-112784718);
        Vector.serialize(outputSerializedData, this.quick_replies);
    }
}
