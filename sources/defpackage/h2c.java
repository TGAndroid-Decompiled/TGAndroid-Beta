package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class h2c extends TLObject {
    public long access_hash;
    public long channel_id;

    public static h2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1343524562:
                tLObject = new TLObject();
                break;
            case -292807034:
                tLObject = new TLObject();
                break;
            case -212145112:
                tLObject = new TLObject();
                break;
            case 707290417:
                tLObject = new TLObject();
                break;
            case 1536380829:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (h2c) TLObject.TLdeserialize("InputChannel", tLObject, inputSerializedData, i, z);
    }
}
