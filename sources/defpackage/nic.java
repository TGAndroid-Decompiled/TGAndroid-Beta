package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class nic extends TLObject {
    public long channel_id;
    public boolean comments;
    public int flags;
    public int max_id;
    public int read_max_id;
    public ArrayList<ukc> recent_repliers = new ArrayList<>();
    public int replies;
    public int replies_pts;

    public static nic a(InputSerializedData inputSerializedData, int i, boolean z) {
        nic nicVar;
        if (i != -2083123262) {
            if (i != 1093204652) {
                nicVar = null;
            } else {
                nicVar = new nic();
            }
        } else {
            nicVar = new nic();
        }
        return (nic) TLObject.TLdeserialize("MessageReplies", nicVar, inputSerializedData, i, z);
    }
}
