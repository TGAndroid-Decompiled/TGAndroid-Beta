package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class rqd extends TLObject {
    public long attributes_hash;
    public int count;
    public int flags;
    public String next_offset;
    public int unlisted_count;
    public ArrayList<fwc> gifts = new ArrayList<>();
    public ArrayList<hwc> attributes = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<iwc> counters = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static rqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        rqd rqdVar;
        if (i != -1803939105) {
            if (i != 1330206437) {
                rqdVar = null;
            } else {
                rqdVar = new rqd();
            }
        } else {
            rqdVar = new rqd();
        }
        return (rqd) TLObject.TLdeserialize("payments.ResaleStarGifts", rqdVar, inputSerializedData, i, z);
    }
}
