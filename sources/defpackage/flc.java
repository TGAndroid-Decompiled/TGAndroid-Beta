package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public abstract class flc extends TLObject {
    public boolean checkedExpired;
    public int flags;
    public int max_read_id;
    public ukc peer;
    public ArrayList<TL_stories.StoryItem> stories = new ArrayList<>();

    public static flc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_peerStories_layer162;
        if (i != -2045664768) {
            if (i != -1707742823) {
                tL_peerStories_layer162 = null;
            } else {
                tL_peerStories_layer162 = new flc();
            }
        } else {
            tL_peerStories_layer162 = new TL_stories.TL_peerStories_layer162();
        }
        return (flc) TLObject.TLdeserialize("PeerStories", tL_peerStories_layer162, inputSerializedData, i, z);
    }
}
