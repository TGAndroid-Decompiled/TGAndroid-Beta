package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class u9c extends TLObject {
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
    public ArrayList<mac> prices = new ArrayList<>();
    public ArrayList<Long> suggested_tip_amounts = new ArrayList<>();

    public static u9c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject u9cVar;
        if (i != 77522308) {
            if (i != 1048946971) {
                if (i != 1572428309) {
                    u9cVar = null;
                } else {
                    u9cVar = new u9c();
                }
            } else {
                u9cVar = new TLRPC.TL_invoice_layer163();
            }
        } else {
            u9cVar = new u9c();
        }
        return (u9c) TLObject.TLdeserialize("Invoice", u9cVar, inputSerializedData, i, z);
    }
}
