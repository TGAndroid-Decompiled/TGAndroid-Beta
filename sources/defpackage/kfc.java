package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class kfc extends TLObject {
    public boolean big;
    public int date;
    public boolean dateIsSeen;
    public int flags;
    public boolean my;
    public cic peer_id;
    public TLRPC.Reaction reaction;
    public boolean unread;

    public static kfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1938180548:
                tLObject = new TLObject();
                break;
            case -1826077446:
                tLObject = new TLRPC.TL_messagePeerReaction_layer137();
                break;
            case -1319698788:
                tLObject = new TLRPC.TL_messagePeerReaction_layer154();
                break;
            case 1370914559:
                tLObject = new TLRPC.TL_messagePeerReaction_layer144();
                break;
            default:
                tLObject = null;
                break;
        }
        return (kfc) TLObject.TLdeserialize("MessagePeerReaction", tLObject, inputSerializedData, i, z);
    }
}
