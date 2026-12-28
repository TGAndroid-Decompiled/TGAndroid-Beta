package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class med extends TLObject {
    public int period;

    public static med a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1189515689) {
            if (i != 71908351) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (med) TLObject.TLdeserialize("messages.WidgetPublicData", tLObject, inputSerializedData, i, z);
    }
}
