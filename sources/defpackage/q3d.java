package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q3d extends TLMethod {
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1571952873 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (jlc) TLObject.TLdeserialize("messages.checkedHistoryImportPeer", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.checkHistoryImportPeer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1573261059);
        this.peer.serializeToStream(outputSerializedData);
    }
}
