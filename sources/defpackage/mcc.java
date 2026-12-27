package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mcc extends x9c {
    public TLRPC.Peer peer;
    public long query_id;
    public n5c result;

    @Override
    public final String getName() {
        return "updateJoinChatWebViewDecision";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.query_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1734105024:
                tLObject = new TLObject();
                break;
            case -1374344599:
                tLObject = new TLObject();
                break;
            case -689719277:
                tLObject = new TLObject();
                break;
            case 251265428:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        this.result = (n5c) TLObject.TLdeserialize("JoinChatBotResult", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1112768912);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        this.result.serializeToStream(outputSerializedData);
    }
}
