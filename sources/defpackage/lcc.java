package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class lcc extends TLObject {
    public String currency;
    public boolean email_requested;
    public boolean email_to_provider;
    public int flags;
    public boolean flexible;
    public long max_tip_amount;
    public boolean name_requested;
    public boolean phone_requested;
    public boolean phone_to_provider;
    public boolean recurring;
    public boolean shipping_address_requested;
    public int subscription_period;
    public String terms_url;
    public boolean test;
    public ArrayList<ddc> prices = new ArrayList<>();
    public ArrayList<Long> suggested_tip_amounts = new ArrayList<>();

    public static lcc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject lccVar;
        if (i != 77522308) {
            if (i != 1048946971) {
                if (i != 1572428309) {
                    lccVar = null;
                } else {
                    lccVar = new lcc();
                }
            } else {
                lccVar = new TLRPC.TL_invoice_layer163();
            }
        } else {
            lccVar = new lcc();
        }
        return (lcc) TLObject.TLdeserialize("Invoice", lccVar, inputSerializedData, i, z);
    }
}
