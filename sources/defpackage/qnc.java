package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public abstract class qnc extends TLObject {
    public boolean checkedExpired;
    public int flags;
    public int max_read_id;
    public bnc peer;
    public ArrayList<e0d> stories = new ArrayList<>();

    public static qnc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_peerStories_layer162;
        if (i != -2045664768) {
            if (i != -1707742823) {
                tL_peerStories_layer162 = null;
            } else {
                tL_peerStories_layer162 = new qnc();
            }
        } else {
            tL_peerStories_layer162 = new TL_stories.TL_peerStories_layer162();
        }
        return (qnc) TLObject.TLdeserialize("PeerStories", tL_peerStories_layer162, inputSerializedData, i, z);
    }
}
