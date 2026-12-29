package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class d1c extends TLObject {
    public h4c ai_style;
    public int date;
    public long effect;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public String message;
    public boolean no_webpage;
    public k9c reply_to;
    public qoc rich_message;
    public zuc suggested_post;

    public static d1c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject d1cVar;
        switch (i) {
            case -1763006997:
                d1cVar = new d1c();
                break;
            case -1666067206:
                d1cVar = new d1c();
                break;
            case -1169445179:
                d1cVar = new g1c((byte) 1);
                break;
            case -40996577:
                d1cVar = new TLRPC.TL_draftMessage_layer165();
                break;
            case 453805082:
                d1cVar = new g1c((byte) 0);
                break;
            case 583289800:
                d1cVar = new d1c();
                break;
            case 761606687:
                d1cVar = new d1c();
                break;
            case 1070397423:
                d1cVar = new d1c();
                break;
            case 1627271828:
                d1cVar = new d1c();
                break;
            default:
                d1cVar = null;
                break;
        }
        return (d1c) TLObject.TLdeserialize("DraftMessage", d1cVar, inputSerializedData, i, z);
    }
}
