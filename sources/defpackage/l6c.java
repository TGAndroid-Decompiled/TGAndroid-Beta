package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
public final class l6c extends TLObject {
    public static final int a = 0;
    public ArrayList<TL_iv.pageTableCell> cells = new ArrayList<>();

    @Override
    public final String getName() {
        return "pageTableRow";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.cells = Vector.deserialize(inputSerializedData, new b1c((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-524237339);
        Vector.serialize(outputSerializedData, this.cells);
    }
}
