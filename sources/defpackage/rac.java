package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class rac extends gac {
    @Override
    public final String getName() {
        return "messageActionChatAddUser";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(365886720);
        Vector.serializeLong(outputSerializedData, this.users);
    }
}
