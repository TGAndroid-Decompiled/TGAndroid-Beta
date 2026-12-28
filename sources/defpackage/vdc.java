package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class vdc extends ibc {
    public ArrayList<rnc> types;

    @Override
    public final String getName() {
        return "messageActionSecureValuesSent";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.types = Vector.deserializeEnum(inputSerializedData, new dpb((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-648257196);
        Vector.serializeEnum(outputSerializedData, this.types);
    }
}
