package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class bsb extends TLObject {
    public String about;
    public boolean can_refulfill_subscription;
    public boolean channel;
    public iqb chat;
    public int color;
    public int expires;
    public boolean fake;
    public boolean megagroup;
    public ArrayList<s8d> participants = new ArrayList<>();
    public int participants_count;
    public TLRPC.Photo photo;
    public boolean request_needed;
    public boolean scam;
    public long subscription_form_id;
    public gyc subscription_pricing;
    public String title;
    public boolean verified;

    public static bsb a(InputSerializedData inputSerializedData, int i, boolean z) {
        bsb bsbVar;
        switch (i) {
            case -840897472:
                bsbVar = new bsb();
                break;
            case -26920803:
                bsbVar = new bsb();
                break;
            case 806110401:
                bsbVar = new bsb();
                bsbVar.color = 0;
                break;
            case 1516793212:
                bsbVar = new bsb();
                break;
            case 1553807106:
                bsbVar = new bsb();
                break;
            case 1634294960:
                bsbVar = new bsb();
                break;
            default:
                bsbVar = null;
                break;
        }
        return (bsb) TLObject.TLdeserialize("ChatInvite", bsbVar, inputSerializedData, i, z);
    }
}
