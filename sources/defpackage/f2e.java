package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class f2e extends TLMethod {
    public ArrayList<u5c> peers = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ofd ofdVar;
        if (-1488325659 != i) {
            ofdVar = null;
        } else {
            ofdVar = new ofd();
        }
        return (ofd) TLObject.TLdeserialize("messages.peerDialogs", ofdVar, inputSerializedData, i, z);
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
