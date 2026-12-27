package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class ndc extends x9c {
    public ArrayList<u6c> peers;

    @Override
    public final String getName() {
        return "updatePeerLocated";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peers = Vector.deserialize(inputSerializedData, new b1c((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1263546448);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
