package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class h5c extends z4c {
    public ArrayList<w7c> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputPrivacyValueDisallowUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = Vector.deserialize(inputSerializedData, new nkb((byte) 13), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1877932953);
        Vector.serialize(outputSerializedData, this.users);
    }
}
