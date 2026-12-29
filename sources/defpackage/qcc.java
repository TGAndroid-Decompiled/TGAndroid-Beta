package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class qcc extends pcc {
    public ArrayList<pcc> value;

    @Override
    public final String getName() {
        return "jsonArray";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.value = Vector.deserialize(inputSerializedData, new xrb((byte) 13), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-146520221);
        Vector.serialize(outputSerializedData, this.value);
    }
}
