package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class fuc extends zsc {
    public ArrayList<wxb> dc_options;

    @Override
    public final String getName() {
        return "updateDcOptions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dc_options = Vector.deserialize(inputSerializedData, new dpb((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1906403213);
        Vector.serialize(outputSerializedData, this.dc_options);
    }
}
