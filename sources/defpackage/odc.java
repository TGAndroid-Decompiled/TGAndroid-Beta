package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class odc extends x9c {
    public TLRPC.Peer peer;
    public TLRPC.PeerSettings settings;

    @Override
    public final String getName() {
        return "updatePeerSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.settings = TLRPC.PeerSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1786671974);
        this.peer.serializeToStream(outputSerializedData);
        this.settings.serializeToStream(outputSerializedData);
    }
}
