package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class c6c extends TLObject {
    public static c6c a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (c6c) TLObject.TLdeserialize("InputSecureFile", tLObject, inputSerializedData, i, z);
    }
}
