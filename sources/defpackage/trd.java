package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class trd extends TLObject {
    public int flags;
    public String next_offset;
    public long subscriptions_missing_balance;
    public String subscriptions_next_offset;
    public xxc balance = zbi.b(0);
    public ArrayList<fyc> subscriptions = new ArrayList<>();
    public ArrayList<kyc> history = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static trd a(InputSerializedData inputSerializedData, int i, boolean z) {
        trd trdVar;
        if (i != -1141231252) {
            if (i != 1822222573) {
                trdVar = null;
            } else {
                trdVar = new trd();
            }
        } else {
            trdVar = new trd();
        }
        return (trd) TLObject.TLdeserialize("payments.StarsStatus", trdVar, inputSerializedData, i, z);
    }
}
