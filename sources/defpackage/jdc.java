package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class jdc extends x9c {
    public TLRPC.PeerNotifySettings notify_settings;
    public TLRPC.NotifyPeer peer;

    @Override
    public final String getName() {
        return "updateNotifySettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.NotifyPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = TLRPC.PeerNotifySettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1094555409);
        this.peer.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
    }
}
