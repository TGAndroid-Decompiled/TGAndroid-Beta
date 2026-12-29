package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class o2c extends TLObject {
    public long admin_id;
    public int date;
    public int expire_date;
    public boolean expired;
    public int flags;
    public ArrayList<k2d> importers;
    public String link;
    public boolean permanent;
    public boolean request_needed;
    public int requested;
    public boolean revoked;
    public int start_date;
    public int subscription_expired;
    public jtc subscription_pricing;
    public String title;
    public int usage;
    public int usage_limit;

    public static o2c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1574126186:
                tLObject = new TLObject();
                break;
            case -1316944408:
                tLObject = new q2c((byte) 1);
                break;
            case -317687113:
                tLObject = new TLObject();
                break;
            case -64092740:
                tLObject = new TLRPC.TL_chatInviteExported_layer122();
                break;
            case 179611673:
                tLObject = new q2c((byte) 2);
                break;
            case 1776236393:
                tLObject = new TLRPC.TL_chatInviteEmpty_layer122();
                break;
            case 1847917725:
                tLObject = new q2c((byte) 0);
                break;
            default:
                tLObject = null;
                break;
        }
        return (o2c) TLObject.TLdeserialize("ExportedChatInvite", tLObject, inputSerializedData, i, z);
    }
}
