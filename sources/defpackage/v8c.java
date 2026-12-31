package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class v8c extends u8c {
    public ArrayList<u8c> value;

    @Override
    public final String getName() {
        return "jsonArray";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.value = Vector.deserialize(inputSerializedData, new nkb((byte) 21), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-146520221);
        Vector.serialize(outputSerializedData, this.value);
    }
}
