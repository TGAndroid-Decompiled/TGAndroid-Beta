package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rqc extends TLObject {
    public boolean chosen;
    public int chosen_order;
    public int count;
    public int flags;
    public int lastDrawnPosition;
    public qqc reaction;

    public static rqc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1546531968) {
            if (i != 1873957073) {
                tLObject = null;
            } else {
                tLObject = new TLRPC.TL_reactionCount_layer144();
            }
        } else {
            tLObject = new TLObject();
        }
        return (rqc) TLObject.TLdeserialize("ReactionCount", tLObject, inputSerializedData, i, z);
    }
}
