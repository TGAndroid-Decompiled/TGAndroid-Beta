package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ipc extends TLObject {
    public static ipc a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (ipc) TLObject.TLdeserialize("SecureFile", tLObject, inputSerializedData, i, z);
    }
}
