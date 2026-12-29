package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class h0c extends TLObject {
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
    public ArrayList<g8c> pinned_peers = new ArrayList<>();
    public ArrayList<g8c> include_peers = new ArrayList<>();
    public ArrayList<g8c> exclude_peers = new ArrayList<>();

    public static h0c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject h0cVar;
        switch (i) {
            case -1772913705:
                h0cVar = new h0c();
                break;
            case -1612542300:
                h0cVar = new TLRPC.TL_dialogFilterChatlist_layer195();
                break;
            case -1438177711:
                h0cVar = new h0c();
                break;
            case -699792216:
                h0cVar = new TLRPC.TL_dialogFilterChatlist_layer175();
                break;
            case 909284270:
                h0cVar = new h0c();
                break;
            case 1605718587:
                h0cVar = new TLRPC.TL_dialogFilter_layer195();
                break;
            case 1949890536:
                h0cVar = new TLRPC.TL_dialogFilter_layer175();
                break;
            default:
                h0cVar = null;
                break;
        }
        return (h0c) TLObject.TLdeserialize("DialogFilter", h0cVar, inputSerializedData, i, z);
    }
}
