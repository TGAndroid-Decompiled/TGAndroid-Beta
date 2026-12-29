package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class g9c extends y8c {
    public ArrayList<sbc> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputPrivacyValueDisallowUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = Vector.deserialize(inputSerializedData, new xrb((byte) 8), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1877932953);
        Vector.serialize(outputSerializedData, this.users);
    }
}
