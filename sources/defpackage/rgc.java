package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rgc extends TLObject {
    public boolean big;
    public int date;
    public boolean dateIsSeen;
    public int flags;
    public boolean my;
    public bnc peer_id;
    public qqc reaction;
    public boolean unread;

    public static rgc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1938180548:
                tLObject = new TLObject();
                break;
            case -1826077446:
                tLObject = new TLRPC.TL_messagePeerReaction_layer137();
                break;
            case -1319698788:
                tLObject = new tgc((byte) 1);
                break;
            case 1370914559:
                tLObject = new tgc((byte) 0);
                break;
            default:
                tLObject = null;
                break;
        }
        return (rgc) TLObject.TLdeserialize("MessagePeerReaction", tLObject, inputSerializedData, i, z);
    }
}
