package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class f8c extends d8c {
    public ArrayList<d8c> types;

    @Override
    public final String getName() {
        return "secureRequiredTypeOneOf";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.types = Vector.deserialize(inputSerializedData, new cld((byte) 12), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(41187252);
        Vector.serialize(outputSerializedData, this.types);
    }
}
