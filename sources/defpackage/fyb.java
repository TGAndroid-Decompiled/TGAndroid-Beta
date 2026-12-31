package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class fyb extends TLObject {
    public boolean closed;
    public int date;
    public svb draft;
    public int flags;
    public bnc from_id;
    public ArrayList<z77> groupedMessages;
    public boolean hidden;
    public int icon_color;
    public long icon_emoji_id;
    public int id;
    public boolean isShort;
    public boolean my;
    public boolean nopaid_messages_exception;
    public knc notify_settings;
    public bnc peer;
    public boolean pinned;
    public int pinnedOrder;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public String searchQuery;
    public String title;
    public boolean title_missing;
    public fac topMessage;
    public int top_message;
    public fac topicStartMessage;
    public int totalMessagesCount;
    public int unread_count;
    public int unread_mentions_count;
    public int unread_poll_votes_count;
    public int unread_reactions_count;

    public static fyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.TL_forumTopic_layer215 tL_forumTopic_layer215;
        switch (i) {
            case -838922550:
                ?? tLObject = new TLObject();
                tLObject.unread_poll_votes_count = 0;
                tL_forumTopic_layer215 = tLObject;
                break;
            case -52766699:
                tL_forumTopic_layer215 = new TLObject();
                break;
            case 37687451:
                tL_forumTopic_layer215 = new TLObject();
                break;
            case 1495324380:
                tL_forumTopic_layer215 = new TLRPC.TL_forumTopic_layer147();
                break;
            case 1903173033:
                tL_forumTopic_layer215 = new TLRPC.TL_forumTopic_layer215();
                break;
            default:
                tL_forumTopic_layer215 = null;
                break;
        }
        return (fyb) TLObject.TLdeserialize("ForumTopic", tL_forumTopic_layer215, inputSerializedData, i, z);
    }
}
