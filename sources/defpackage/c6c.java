package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class c6c extends TLObject {
    public static c6c a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (c6c) TLObject.TLdeserialize("NotificationSound", tLObject, inputSerializedData, i, z);
    }
}
