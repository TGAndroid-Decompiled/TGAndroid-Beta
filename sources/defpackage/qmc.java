package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qmc extends TLObject {
    public static qmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -534283678) {
            if (i != 1679398724) {
                if (i != 2097791614) {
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
        return (qmc) TLObject.TLdeserialize("SecureFile", tLObject, inputSerializedData, i, z);
    }
}
