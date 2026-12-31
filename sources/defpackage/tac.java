package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class tac extends gac {
    @Override
    public final String getName() {
        return "messageActionChatCreate";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.users = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1119368275);
        outputSerializedData.writeString(this.title);
        Vector.serializeLong(outputSerializedData, this.users);
    }
}
