package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ezc extends TLObject {
    public long chat_id;
    public int date;
    public int flags;
    public long from_id;
    public hfc fwd_from;
    public int id;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean out;
    public int pts;
    public int pts_count;
    public TLRPC.MessageReplyHeader reply_to;
    public int seq;
    public int seq_start;
    public boolean silent;
    public int ttl_period;
    public zsc update;
    public long user_id;
    public long via_bot_id;
    public ArrayList<zsc> updates = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    public static ezc a(InputSerializedData inputSerializedData, int i, boolean z) {
        ezc ezcVar;
        switch (i) {
            case -1877614335:
                ezcVar = new ezc();
                break;
            case -484987010:
                ezcVar = new ezc();
                break;
            case 826001400:
                ezcVar = new ezc();
                break;
            case 1299050149:
                ezcVar = new ezc();
                break;
            case 1918567619:
                ezcVar = new ezc();
                break;
            case 1957577280:
                ezcVar = new ezc();
                break;
            case 2027216577:
                ezcVar = new ezc();
                break;
            default:
                ezcVar = null;
                break;
        }
        return (ezc) TLObject.TLdeserialize("Updates", ezcVar, inputSerializedData, i, z);
    }
}
