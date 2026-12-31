package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class q3d extends a2d {
    public ArrayList<Integer> order;

    @Override
    public final String getName() {
        return "updateDialogFilterOrder";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.order = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1512627963);
        Vector.serializeInt(outputSerializedData, this.order);
    }
}
