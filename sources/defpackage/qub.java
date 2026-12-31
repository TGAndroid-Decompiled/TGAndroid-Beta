package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qub extends TLObject {
    public long community_id;
    public svb draft;
    public int flags;
    public int folder_id;
    public long id;
    public boolean isFolder;
    public int last_message_date;
    public knc notify_settings;
    public bnc peer;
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

    public static qub a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject hvbVar;
        switch (i) {
            case -1460809483:
                hvbVar = new hvb((byte) 0);
                break;
            case -712374074:
                hvbVar = new hvb((byte) 1);
                break;
            case -141948557:
                hvbVar = new TLObject();
                break;
            case -58066957:
                hvbVar = new TLObject();
                break;
            case 1908216652:
                hvbVar = new gvb();
                break;
            default:
                hvbVar = null;
                break;
        }
        return (qub) TLObject.TLdeserialize("Dialog", hvbVar, inputSerializedData, i, z);
    }
}
