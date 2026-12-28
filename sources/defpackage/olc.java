package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class olc extends TLObject {
    public static olc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1917633461) {
            if (i != -253435722) {
                if (i != 1862904881) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.options = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (olc) TLObject.TLdeserialize("ReportResult", tLObject, inputSerializedData, i, z);
    }
}
