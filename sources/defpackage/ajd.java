package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public abstract class ajd extends TLObject {
    public int flags;
    public String next_offset;
    public long subscriptions_missing_balance;
    public String subscriptions_next_offset;
    public TL_stars.StarsAmount balance = TL_stars.StarsAmount.ofStars(0);
    public ArrayList<itc> subscriptions = new ArrayList<>();
    public ArrayList<TL_stars.StarsTransaction> history = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    public static ajd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_payments_starsStatus_layer194;
        if (i != -1141231252) {
            if (i != 1822222573) {
                tL_payments_starsStatus_layer194 = null;
            } else {
                tL_payments_starsStatus_layer194 = new ajd();
            }
        } else {
            tL_payments_starsStatus_layer194 = new TL_stars.TL_payments_starsStatus_layer194();
        }
        return (ajd) TLObject.TLdeserialize("payments.StarsStatus", tL_payments_starsStatus_layer194, inputSerializedData, i, z);
    }
}
