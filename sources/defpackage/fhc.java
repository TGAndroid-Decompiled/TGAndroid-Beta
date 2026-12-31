package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class fhc extends TLObject {
    public long channel_id;
    public boolean comments;
    public int flags;
    public int max_id;
    public int read_max_id;
    public ArrayList<bnc> recent_repliers = new ArrayList<>();
    public int replies;
    public int replies_pts;

    public static fhc a(InputSerializedData inputSerializedData, int i, boolean z) {
        fhc fhcVar;
        if (i != -2083123262) {
            if (i != 1093204652) {
                fhcVar = null;
            } else {
                fhcVar = new fhc();
            }
        } else {
            fhcVar = new fhc();
        }
        return (fhc) TLObject.TLdeserialize("MessageReplies", fhcVar, inputSerializedData, i, z);
    }
}
