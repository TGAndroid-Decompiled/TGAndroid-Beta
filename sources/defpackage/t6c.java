package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t6c extends TLObject {
    public static final int a = 0;
    public int date;
    public TLRPC.Peer peer_id;

    @Override
    public final String getName() {
        return "peerBlocked";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-386039788);
        this.peer_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
