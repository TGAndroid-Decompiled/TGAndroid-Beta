package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class f7d extends TLObject {
    public ArrayList<sxb> contacts = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "contacts.contactBirthdays";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contacts = Vector.deserialize(inputSerializedData, new y6d((byte) 3), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(290452237);
        Vector.serialize(outputSerializedData, this.contacts);
        Vector.serialize(outputSerializedData, this.users);
    }
}
