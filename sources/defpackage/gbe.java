package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gbe extends TLMethod {
    public ArrayList<y0c> peers = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ynd yndVar;
        if (-1488325659 != i) {
            yndVar = null;
        } else {
            yndVar = new ynd();
        }
        return (ynd) TLObject.TLdeserialize("messages.peerDialogs", yndVar, inputSerializedData, i, z);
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
