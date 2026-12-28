package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class huc extends zsc {
    public ArrayList<Integer> ids;
    public cic peer;

    @Override
    public final String getName() {
        return "updateDeleteEphemeralMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.ids = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1457257720);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.ids);
    }
}
