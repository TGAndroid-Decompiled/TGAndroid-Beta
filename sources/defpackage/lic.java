package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class lic extends TLObject {
    public boolean anonymous;
    public int count;
    public int flags;
    public boolean my;
    public ukc peer_id;
    public boolean top;

    public static lic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageReactor_old;
        if (i != -285158328) {
            if (i != 1269016922) {
                tL_messageReactor_old = null;
            } else {
                tL_messageReactor_old = new TLObject();
            }
        } else {
            tL_messageReactor_old = new TLRPC.TL_messageReactor_old();
        }
        return (lic) TLObject.TLdeserialize("MessageReactor", tL_messageReactor_old, inputSerializedData, i, z);
    }
}
