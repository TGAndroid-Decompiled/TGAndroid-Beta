package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class a8c extends TLObject {
    public static a8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 569137759) {
            if (i != 2103482845) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (a8c) TLObject.TLdeserialize("SecurePlainData", tLObject, inputSerializedData, i, z);
    }
}
