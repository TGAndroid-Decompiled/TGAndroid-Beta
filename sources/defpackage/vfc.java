package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class vfc extends TLObject {
    public long channel_id;
    public boolean comments;
    public int flags;
    public int max_id;
    public int read_max_id;
    public ArrayList<cic> recent_repliers = new ArrayList<>();
    public int replies;
    public int replies_pts;

    public static vfc a(InputSerializedData inputSerializedData, int i, boolean z) {
        vfc vfcVar;
        if (i != -2083123262) {
            if (i != 1093204652) {
                vfcVar = null;
            } else {
                vfcVar = new vfc();
            }
        } else {
            vfcVar = new vfc();
        }
        return (vfc) TLObject.TLdeserialize("MessageReplies", vfcVar, inputSerializedData, i, z);
    }
}
