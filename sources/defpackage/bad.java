package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class bad extends aad {
    @Override
    public final String getName() {
        return "contacts.contacts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contacts = Vector.deserialize(inputSerializedData, new u9d((byte) 3), z);
        this.saved_count = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-353862078);
        Vector.serialize(outputSerializedData, this.contacts);
        outputSerializedData.writeInt32(this.saved_count);
        Vector.serialize(outputSerializedData, this.users);
    }
}
