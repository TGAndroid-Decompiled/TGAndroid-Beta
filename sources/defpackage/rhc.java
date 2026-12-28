package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class rhc extends TLObject {
    public static final int a = 0;
    public ArrayList<qhc> cells = new ArrayList<>();

    @Override
    public final String getName() {
        return "pageTableRow";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.cells = Vector.deserialize(inputSerializedData, new dpb((byte) 21), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-524237339);
        Vector.serialize(outputSerializedData, this.cells);
    }
}
