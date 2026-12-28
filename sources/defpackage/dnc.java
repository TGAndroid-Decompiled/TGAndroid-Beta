package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class dnc extends bnc {
    public ArrayList<bnc> types;

    @Override
    public final String getName() {
        return "secureRequiredTypeOneOf";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.types = Vector.deserialize(inputSerializedData, new dpb((byte) 24), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(41187252);
        Vector.serialize(outputSerializedData, this.types);
    }
}
