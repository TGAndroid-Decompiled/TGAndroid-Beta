package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class g8c extends TLObject {
    public long access_hash;
    public long channel_id;
    public long chat_id;
    public int msg_id;
    public g8c peer;
    public long user_id;

    public static g8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1667893317:
                tLObject = new TLObject();
                break;
            case -1468331492:
                tLObject = new TLObject();
                break;
            case -1121318848:
                tLObject = new TLObject();
                break;
            case -571955892:
                tLObject = new TLObject();
                break;
            case 396093539:
                tLObject = new TLObject();
                break;
            case 398123750:
                tLObject = new TLObject();
                break;
            case 548253432:
                tLObject = new TLObject();
                break;
            case 666680316:
                tLObject = new TLObject();
                break;
            case 900291769:
                tLObject = new TLObject();
                break;
            case 2072935910:
                tLObject = new TLObject();
                break;
            case 2107670217:
                tLObject = new TLObject();
                break;
            case 2134579434:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (g8c) TLObject.TLdeserialize("InputPeer", tLObject, inputSerializedData, i, z);
    }
}
