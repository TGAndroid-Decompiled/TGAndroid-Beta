package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rub extends TLObject {
    public boolean bots;
    public boolean broadcasts;
    public int color;
    public boolean contacts;
    public boolean exclude_archived;
    public boolean exclude_muted;
    public boolean exclude_read;
    public int flags;
    public boolean groups;
    public boolean has_my_invites;
    public int id;
    public boolean non_contacts;
    public boolean title_noanimate;
    public TLRPC.TL_textWithEntities title = new TLRPC.TL_textWithEntities();
    public ArrayList<h4c> pinned_peers = new ArrayList<>();
    public ArrayList<h4c> include_peers = new ArrayList<>();
    public ArrayList<h4c> exclude_peers = new ArrayList<>();

    public static rub a(InputSerializedData inputSerializedData, int i, boolean z) {
        rub rubVar;
        switch (i) {
            case -1772913705:
                rubVar = new rub();
                break;
            case -1612542300:
                rubVar = new rub();
                break;
            case -1438177711:
                rubVar = new rub();
                break;
            case -699792216:
                rubVar = new rub();
                break;
            case 909284270:
                rubVar = new rub();
                break;
            case 1605718587:
                rubVar = new rub();
                break;
            case 1949890536:
                rubVar = new rub();
                break;
            default:
                rubVar = null;
                break;
        }
        return (rub) TLObject.TLdeserialize("DialogFilter", rubVar, inputSerializedData, i, z);
    }
}
