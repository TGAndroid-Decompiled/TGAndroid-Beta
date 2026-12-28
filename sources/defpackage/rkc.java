package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class rkc extends kkc {
    public ArrayList<Long> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "privacyValueAllowUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1198497870);
        Vector.serializeLong(outputSerializedData, this.users);
    }
}
