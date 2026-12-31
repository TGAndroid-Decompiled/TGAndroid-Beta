package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class g8d extends TLObject {
    public long chat_id;
    public int date;
    public int flags;
    public long from_id;
    public jfc fwd_from;
    public int id;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean out;
    public int pts;
    public int pts_count;
    public ihc reply_to;
    public int seq;
    public int seq_start;
    public boolean silent;
    public int ttl_period;
    public a2d update;
    public long user_id;
    public long via_bot_id;
    public ArrayList<a2d> updates = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<fec> entities = new ArrayList<>();

    public static g8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        g8d g8dVar;
        switch (i) {
            case -1877614335:
                g8dVar = new g8d();
                break;
            case -484987010:
                g8dVar = new g8d();
                break;
            case 826001400:
                g8dVar = new g8d();
                break;
            case 1299050149:
                g8dVar = new g8d();
                break;
            case 1918567619:
                g8dVar = new g8d();
                break;
            case 1957577280:
                g8dVar = new g8d();
                break;
            case 2027216577:
                g8dVar = new g8d();
                break;
            default:
                g8dVar = null;
                break;
        }
        return (g8d) TLObject.TLdeserialize("Updates", g8dVar, inputSerializedData, i, z);
    }
}
