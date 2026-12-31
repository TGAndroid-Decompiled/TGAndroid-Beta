package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class ekd extends dkd {
    public ArrayList<zjd> colors;
    public int hash;

    @Override
    public final String getName() {
        return "help.peerColors";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.colors = Vector.deserialize(inputSerializedData, new mid((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(16313608);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.colors);
    }
}
