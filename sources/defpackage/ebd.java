package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ebd extends TLObject {
    public static ebd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -585598930) {
            if (i != 2094949405) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (ebd) TLObject.TLdeserialize("help.AppConfig", tLObject, inputSerializedData, i, z);
    }
}
