package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ihc extends TLObject {
    public int flags;
    public boolean forum_topic;
    public bnc peer;
    public byte[] poll_option;
    public boolean quote;
    public ArrayList<fec> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<urc> quote_rich;
    public String quote_text;
    public jfc reply_from;
    public mfc reply_media;
    public boolean reply_to_ephemeral;
    public int reply_to_msg_id;
    public bnc reply_to_peer_id;
    public long reply_to_random_id;
    public boolean reply_to_scheduled;
    public int reply_to_top_id;
    public int story_id;
    public int todo_item_id;

    public static ihc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ihcVar;
        switch (i) {
            case -1667711039:
                ihcVar = new ihc();
                break;
            case -1495959709:
                ihcVar = new ihc();
                break;
            case -1346631205:
                ihcVar = new ihc();
                break;
            case -575296651:
                ihcVar = new ihc();
                break;
            case 240843065:
                ihcVar = new ihc();
                break;
            case 462937446:
                ihcVar = new ihc();
                break;
            case 1029445267:
                ihcVar = new TLRPC.TL_messageReplyHeader_layer165_2();
                break;
            case 1763137035:
                ihcVar = new ihc();
                break;
            case 1860946621:
                ihcVar = new ihc();
                break;
            default:
                ihcVar = null;
                break;
        }
        return (ihc) TLObject.TLdeserialize("MessageReplyHeader", ihcVar, inputSerializedData, i, z);
    }
}
