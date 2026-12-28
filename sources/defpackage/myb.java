package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class myb extends TLObject {
    public q1c ai_style;
    public int date;
    public long effect;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public String message;
    public boolean no_webpage;
    public t6c reply_to;
    public ylc rich_message;
    public gsc suggested_post;

    public static myb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject mybVar;
        switch (i) {
            case -1763006997:
                mybVar = new myb();
                break;
            case -1666067206:
                mybVar = new myb();
                break;
            case -1169445179:
                mybVar = new pyb((byte) 1);
                break;
            case -40996577:
                mybVar = new TLRPC.TL_draftMessage_layer165();
                break;
            case 453805082:
                mybVar = new pyb((byte) 0);
                break;
            case 583289800:
                mybVar = new myb();
                break;
            case 761606687:
                mybVar = new myb();
                break;
            case 1070397423:
                mybVar = new myb();
                break;
            case 1627271828:
                mybVar = new myb();
                break;
            default:
                mybVar = null;
                break;
        }
        return (myb) TLObject.TLdeserialize("DraftMessage", mybVar, inputSerializedData, i, z);
    }
}
