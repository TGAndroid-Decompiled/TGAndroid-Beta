package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class kxb extends TLObject {
    public long admin_id;
    public int date;
    public int expire_date;
    public boolean expired;
    public int flags;
    public ArrayList<s8d> importers;
    public String link;
    public boolean permanent;
    public boolean request_needed;
    public int requested;
    public boolean revoked;
    public int start_date;
    public int subscription_expired;
    public gyc subscription_pricing;
    public String title;
    public int usage;
    public int usage_limit;

    public static kxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject lxbVar;
        switch (i) {
            case -1574126186:
                lxbVar = new lxb((byte) 1);
                break;
            case -1316944408:
                lxbVar = new mxb((byte) 2);
                break;
            case -317687113:
                lxbVar = new TLObject();
                break;
            case -64092740:
                lxbVar = new mxb();
                break;
            case 179611673:
                lxbVar = new mxb((byte) 3);
                break;
            case 1776236393:
                lxbVar = new lxb((byte) 0);
                break;
            case 1847917725:
                lxbVar = new mxb((byte) 1);
                break;
            default:
                lxbVar = null;
                break;
        }
        return (kxb) TLObject.TLdeserialize("ExportedChatInvite", lxbVar, inputSerializedData, i, z);
    }
}
