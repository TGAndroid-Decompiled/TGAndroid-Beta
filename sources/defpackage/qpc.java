package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qpc extends TLObject {
    public static qpc a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (qpc) TLObject.TLdeserialize("SecurePlainData", tLObject, inputSerializedData, i, z);
    }
}
