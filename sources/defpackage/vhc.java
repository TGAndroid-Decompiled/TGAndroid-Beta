package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class vhc extends TLObject {
    public static vhc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -732254058) {
            if (i != 982592842) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (vhc) TLObject.TLdeserialize("PasswordKdfAlgo", tLObject, inputSerializedData, i, z);
    }
}
