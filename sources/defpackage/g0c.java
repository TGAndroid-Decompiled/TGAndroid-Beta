package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class g0c extends TLObject {
    public long community_id;
    public d1c draft;
    public int flags;
    public int folder_id;
    public long id;
    public boolean isFolder;
    public int last_message_date;
    public zkc notify_settings;
    public ukc peer;
    public boolean pinned;
    public int pinnedNum;
    public int pts;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public boolean spam;
    public int top_message;
    public int ttl_period;
    public int unread_count;
    public boolean unread_mark;
    public int unread_mentions_count;
    public int unread_poll_votes_count;
    public int unread_reactions_count;
    public boolean view_forum_as_messages;

    public static g0c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_dialog_layer149;
        switch (i) {
            case -1460809483:
                tL_dialog_layer149 = new TLRPC.TL_dialog_layer149();
                break;
            case -712374074:
                tL_dialog_layer149 = new TLRPC.TL_dialog_layer223();
                break;
            case -141948557:
                tL_dialog_layer149 = new TLObject();
                break;
            case -58066957:
                tL_dialog_layer149 = new TLObject();
                break;
            case 1908216652:
                tL_dialog_layer149 = new s0c();
                break;
            default:
                tL_dialog_layer149 = null;
                break;
        }
        return (g0c) TLObject.TLdeserialize("Dialog", tL_dialog_layer149, inputSerializedData, i, z);
    }
}
