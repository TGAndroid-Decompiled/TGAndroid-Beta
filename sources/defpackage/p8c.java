package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class p8c extends TLObject {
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
    public ArrayList<i9c> prices = new ArrayList<>();
    public ArrayList<Long> suggested_tip_amounts = new ArrayList<>();

    public static p8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        p8c p8cVar;
        if (i != 77522308) {
            if (i != 1048946971) {
                if (i != 1572428309) {
                    p8cVar = null;
                } else {
                    p8cVar = new p8c();
                }
            } else {
                p8cVar = new p8c();
            }
        } else {
            p8cVar = new p8c();
        }
        return (p8c) TLObject.TLdeserialize("Invoice", p8cVar, inputSerializedData, i, z);
    }
}
