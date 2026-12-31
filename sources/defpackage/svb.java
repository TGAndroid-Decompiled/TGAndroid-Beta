package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class svb extends TLObject {
    public kzb ai_style;
    public int date;
    public long effect;
    public ArrayList<fec> entities = new ArrayList<>();
    public int flags;
    public String message;
    public boolean no_webpage;
    public l5c reply_to;
    public trc rich_message;
    public b1d suggested_post;

    public static svb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject svbVar;
        switch (i) {
            case -1763006997:
                svbVar = new svb();
                break;
            case -1666067206:
                svbVar = new svb();
                break;
            case -1169445179:
                svbVar = new vvb((byte) 1);
                break;
            case -40996577:
                svbVar = new TLRPC.TL_draftMessage_layer165();
                break;
            case 453805082:
                svbVar = new vvb((byte) 0);
                break;
            case 583289800:
                svbVar = new svb();
                break;
            case 761606687:
                svbVar = new svb();
                break;
            case 1070397423:
                svbVar = new svb();
                break;
            case 1627271828:
                svbVar = new svb();
                break;
            default:
                svbVar = null;
                break;
        }
        return (svb) TLObject.TLdeserialize("DraftMessage", svbVar, inputSerializedData, i, z);
    }
}
