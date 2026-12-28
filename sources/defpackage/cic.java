package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class cic extends TLObject {
    public long channel_id;
    public long chat_id;
    public long user_id;

    public static cic a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1649296275:
                tLObject = new TLObject();
                break;
            case -1566230754:
                tLObject = new TLObject();
                break;
            case -1160714821:
                tLObject = new TLObject();
                break;
            case -1109531342:
                tLObject = new TLObject();
                break;
            case 918946202:
                tLObject = new TLObject();
                break;
            case 1498486562:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (cic) TLObject.TLdeserialize("Peer", tLObject, inputSerializedData, i, z);
    }
}
