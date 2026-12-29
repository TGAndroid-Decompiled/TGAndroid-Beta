package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class lyb extends TLObject {
    public String about;
    public boolean can_refulfill_subscription;
    public boolean channel;
    public bxb chat;
    public int color;
    public int expires;
    public boolean fake;
    public boolean megagroup;
    public ArrayList<k2d> participants = new ArrayList<>();
    public int participants_count;
    public TLRPC.Photo photo;
    public boolean request_needed;
    public boolean scam;
    public long subscription_form_id;
    public jtc subscription_pricing;
    public String title;
    public boolean verified;

    public static lyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject lybVar;
        switch (i) {
            case -840897472:
                lybVar = new lyb();
                break;
            case -26920803:
                lybVar = new lyb();
                break;
            case 806110401:
                lybVar = new TLRPC.TL_chatInvite_layer165();
                break;
            case 1516793212:
                lybVar = new lyb();
                break;
            case 1553807106:
                lybVar = new lyb();
                break;
            case 1634294960:
                lybVar = new lyb();
                break;
            default:
                lybVar = null;
                break;
        }
        return (lyb) TLObject.TLdeserialize("ChatInvite", lybVar, inputSerializedData, i, z);
    }
}
