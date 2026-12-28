package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class pgc extends TLObject {
    public static pgc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2096391452:
                tLObject = new TLObject();
                break;
            case -1746354498:
                tLObject = new TLObject();
                break;
            case -9666487:
                tLObject = new TLObject();
                break;
            case 1863070943:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (pgc) TLObject.TLdeserialize("NotificationSound", tLObject, inputSerializedData, i, z);
    }
}
