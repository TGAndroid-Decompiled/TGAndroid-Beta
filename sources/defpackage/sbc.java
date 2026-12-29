package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class sbc extends TLObject {
    public long access_hash;
    public long user_id;

    public static sbc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1182234929:
                tLObject = new TLObject();
                break;
            case -668391402:
                tLObject = new TLObject();
                break;
            case -233744186:
                tLObject = new TLObject();
                break;
            case -138301121:
                tLObject = new TLObject();
                break;
            case 497305826:
                tLObject = new TLObject();
                break;
            case 756118935:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (sbc) TLObject.TLdeserialize("InputUser", tLObject, inputSerializedData, i, z);
    }
}
