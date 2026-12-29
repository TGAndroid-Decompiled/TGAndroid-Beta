package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public abstract class itc extends TLObject {
    public boolean bot_canceled;
    public boolean can_refulfill;
    public boolean canceled;
    public String chat_invite_hash;
    public int flags;
    public String id;
    public String invoice_slug;
    public boolean missing_balance;
    public ukc peer;
    public z4d photo;
    public jtc pricing;
    public String title;
    public int until_date;

    public static itc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_starsSubscription_old;
        if (i != -797707802) {
            if (i != 779004698) {
                if (i != 1401868056) {
                    tL_starsSubscription_old = null;
                } else {
                    tL_starsSubscription_old = new TLObject();
                }
            } else {
                tL_starsSubscription_old = new TLObject();
            }
        } else {
            tL_starsSubscription_old = new TL_stars.TL_starsSubscription_old();
        }
        return (itc) TLObject.TLdeserialize("StarsSubscription", tL_starsSubscription_old, inputSerializedData, i, z);
    }
}
