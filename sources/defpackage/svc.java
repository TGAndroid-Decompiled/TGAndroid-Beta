package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class svc extends TLObject {
    public static svc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1427448608) {
            if (i != 2050977279) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.backdrops = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (svc) TLObject.TLdeserialize("ShareThemeBackdrops", tLObject, inputSerializedData, i, z);
    }
}
