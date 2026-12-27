package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h7d extends TLMethod {
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-264117680 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (d2c) TLObject.TLdeserialize("chatOnlines", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getOnlines";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1848369232);
        this.peer.serializeToStream(outputSerializedData);
    }
}
