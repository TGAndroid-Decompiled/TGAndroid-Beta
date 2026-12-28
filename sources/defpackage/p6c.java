package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class p6c extends h6c {
    public ArrayList<b9c> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputPrivacyValueDisallowUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = Vector.deserialize(inputSerializedData, new dpb((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1877932953);
        Vector.serialize(outputSerializedData, this.users);
    }
}
