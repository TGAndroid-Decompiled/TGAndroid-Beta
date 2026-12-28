package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class j7c extends TLObject {
    public static j7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 859091184) {
            if (i != 1399317950) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (j7c) TLObject.TLdeserialize("InputSecureFile", tLObject, inputSerializedData, i, z);
    }
}
