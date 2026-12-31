package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class n3d extends a2d {
    public ArrayList<Integer> messages;
    public int shortcut_id;

    @Override
    public final String getName() {
        return "updateDeleteQuickReplyMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1450174413);
        outputSerializedData.writeInt32(this.shortcut_id);
        Vector.serializeInt(outputSerializedData, this.messages);
    }
}
