package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t4d extends TLMethod {
    public TLRPC.TL_chatBannedRights banned_rights;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.editChatDefaultBannedRights";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1517917375);
        this.peer.serializeToStream(outputSerializedData);
        this.banned_rights.serializeToStream(outputSerializedData);
    }
}
