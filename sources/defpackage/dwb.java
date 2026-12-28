package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class dwb extends TLObject {
    public String about;
    public boolean can_refulfill_subscription;
    public boolean channel;
    public tub chat;
    public int color;
    public int expires;
    public boolean fake;
    public boolean megagroup;
    public ArrayList<qzc> participants = new ArrayList<>();
    public int participants_count;
    public TLRPC.Photo photo;
    public boolean request_needed;
    public boolean scam;
    public long subscription_form_id;
    public rqc subscription_pricing;
    public String title;
    public boolean verified;

    public static dwb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dwbVar;
        switch (i) {
            case -840897472:
                dwbVar = new dwb();
                break;
            case -26920803:
                dwbVar = new dwb();
                break;
            case 806110401:
                dwbVar = new TLRPC.TL_chatInvite_layer165();
                break;
            case 1516793212:
                dwbVar = new dwb();
                break;
            case 1553807106:
                dwbVar = new dwb();
                break;
            case 1634294960:
                dwbVar = new dwb();
                break;
            default:
                dwbVar = null;
                break;
        }
        return (dwb) TLObject.TLdeserialize("ChatInvite", dwbVar, inputSerializedData, i, z);
    }
}
