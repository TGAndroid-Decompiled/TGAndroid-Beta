package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class k8d extends TLObject {
    public static k8d a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (k8d) TLObject.TLdeserialize("help.AppConfig", tLObject, inputSerializedData, i, z);
    }
}
