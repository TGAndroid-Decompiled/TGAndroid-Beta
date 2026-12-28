package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class t2d extends TLObject {
    public static t2d a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (t2d) TLObject.TLdeserialize("WidgetQueryType", tLObject, inputSerializedData, i, z);
    }
}
