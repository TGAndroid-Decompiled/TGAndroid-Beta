package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class uoc extends TLObject {
    public boolean chosen;
    public boolean correct;
    public int flags;
    public byte[] option;
    public ArrayList<bnc> recent_voters;
    public int voters;

    public static uoc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 910500618) {
            if (i != 997055186) {
                tLObject = null;
            } else {
                tLObject = new TLRPC.TL_pollAnswerVoters_layer223();
            }
        } else {
            tLObject = new TLObject();
        }
        return (uoc) TLObject.TLdeserialize("PollAnswerVoters", tLObject, inputSerializedData, i, z);
    }
}
