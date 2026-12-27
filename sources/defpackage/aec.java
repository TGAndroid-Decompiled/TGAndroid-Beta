package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class aec extends x9c {
    public ArrayList<i7c> quick_replies;

    @Override
    public final String getName() {
        return "updateQuickReplies";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.quick_replies = Vector.deserialize(inputSerializedData, new b1c((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-112784718);
        Vector.serialize(outputSerializedData, this.quick_replies);
    }
}
