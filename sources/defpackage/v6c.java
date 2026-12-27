package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class v6c extends u6c {
    public int distance;
    public int expires;
    public TLRPC.Peer peer;

    @Override
    public final String getName() {
        return "peerLocated";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.expires = inputSerializedData.readInt32(z);
        this.distance = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-901375139);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.expires);
        outputSerializedData.writeInt32(this.distance);
    }
}
