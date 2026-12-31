package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class fnb extends TLObject {
    public static fnb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1007487743) {
            if (i != -910564679) {
                if (i != -867328308) {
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
        return (fnb) TLObject.TLdeserialize("BusinessAwayMessageSchedule", tLObject, inputSerializedData, i, z);
    }
}
