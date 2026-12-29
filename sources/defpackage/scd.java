package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class scd extends TLObject {
    public static scd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tcdVar;
        if (i != -843329861) {
            if (i != -395967805) {
                tcdVar = null;
            } else {
                tcdVar = new TLObject();
            }
        } else {
            tcdVar = new tcd();
        }
        return (scd) TLObject.TLdeserialize("messages.AllStickers", tcdVar, inputSerializedData, i, z);
    }
}
