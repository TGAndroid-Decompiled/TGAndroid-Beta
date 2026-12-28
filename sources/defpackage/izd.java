package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class izd extends TLMethod {
    public ArrayList<d3c> peers = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        vcd vcdVar;
        if (-1488325659 != i) {
            vcdVar = null;
        } else {
            vcdVar = new vcd();
        }
        return (vcd) TLObject.TLdeserialize("messages.peerDialogs", vcdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getPeerDialogs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-462373635);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
