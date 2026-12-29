package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class o7d extends TLObject {
    public static o7d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1021538482) {
            if (i != 2045480115) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.external_exceptions = new ArrayList<>();
                tLObject2.inapp_exceptions = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (o7d) TLObject.TLdeserialize("account.WebBrowserSettings", tLObject, inputSerializedData, i, z);
    }
}
