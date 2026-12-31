package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class egd extends TLObject {
    public static egd a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (egd) TLObject.TLdeserialize("auth.Authorization", tLObject, inputSerializedData, i, z);
    }
}
