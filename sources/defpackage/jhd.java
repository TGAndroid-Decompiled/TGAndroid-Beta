package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jhd extends TLMethod {
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1230586490 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.prepaid_giveaways = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (opc) TLObject.TLdeserialize("premium.boostsStatus", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "premium.getBoostsStatus";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(70197089);
        this.peer.serializeToStream(outputSerializedData);
    }
}
