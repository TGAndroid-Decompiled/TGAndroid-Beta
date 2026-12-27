package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j6d extends TLMethod {
    public String link;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return rlc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getExportedChatInvite";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1937010524);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.link);
    }
}
