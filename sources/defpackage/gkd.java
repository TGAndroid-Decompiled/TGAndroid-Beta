package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class gkd extends TLObject {
    public String currency;
    public long monthly_amount;
    public String status_text;
    public ArrayList<fec> status_entities = new ArrayList<>();
    public ArrayList<String> video_sections = new ArrayList<>();
    public ArrayList<TLRPC.Document> videos = new ArrayList<>();
    public ArrayList<rpc> period_options = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static gkd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_help_premiumPromo_layer144;
        if (i != -1974518743) {
            if (i != -533328101) {
                if (i != 1395946908) {
                    tL_help_premiumPromo_layer144 = null;
                } else {
                    tL_help_premiumPromo_layer144 = new gkd();
                }
            } else {
                tL_help_premiumPromo_layer144 = new TLRPC.TL_help_premiumPromo_layer140();
            }
        } else {
            tL_help_premiumPromo_layer144 = new TLRPC.TL_help_premiumPromo_layer144();
        }
        gkd gkdVar = (gkd) TLObject.TLdeserialize("help.PremiumPromo", tL_help_premiumPromo_layer144, inputSerializedData, i, z);
        if (gkdVar != null && gkdVar.currency != null) {
            ?? tLObject = new TLObject();
            tLObject.months = 1;
            tLObject.currency = gkdVar.currency;
            tLObject.amount = gkdVar.monthly_amount;
            tLObject.store_product = "telegram_premium";
            gkdVar.period_options.add(tLObject);
        }
        return gkdVar;
    }
}
