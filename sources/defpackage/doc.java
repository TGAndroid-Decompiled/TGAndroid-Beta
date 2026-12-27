package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class doc extends TLObject {
    public long bot_id;
    public String credentials_title;
    public String currency;
    public int date;
    public String description;
    public TLRPC.TL_paymentRequestedInfo info;
    public TLRPC.TL_invoice invoice;
    public TLRPC.WebDocument photo;
    public long provider_id;
    public u8c shipping;
    public long tip_amount;
    public String title;
    public long total_amount;
    public String transaction_id;
    public ArrayList<TLRPC.User> users = new ArrayList<>();
}
