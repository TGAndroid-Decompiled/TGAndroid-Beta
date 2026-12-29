package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class c8d extends TLObject {
    public static c8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 782418132) {
            if (i != 872119224) {
                if (i != 1148485274) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (c8d) TLObject.TLdeserialize("auth.Authorization", tLObject, inputSerializedData, i, z);
    }
}
