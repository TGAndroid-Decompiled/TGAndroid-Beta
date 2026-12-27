package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qgc extends TLObject {
    public static qgc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -12897356) {
            if (i != 383307531) {
                if (i != 421545948) {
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
        return (qgc) TLObject.TLdeserialize("WidgetQueryType", tLObject, inputSerializedData, i, z);
    }
}
