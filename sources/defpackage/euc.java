package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class euc extends cuc {
    public ArrayList<cuc> types;

    @Override
    public final String getName() {
        return "secureRequiredTypeOneOf";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.types = Vector.deserialize(inputSerializedData, new zgc((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(41187252);
        Vector.serialize(outputSerializedData, this.types);
    }
}
