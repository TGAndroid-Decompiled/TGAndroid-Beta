package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class rbc extends ibc {
    public static final int constructor = 365886720;

    @Override
    public String getName() {
        return "messageActionChatAddUser";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(365886720);
        Vector.serializeLong(outputSerializedData, this.users);
    }
}
