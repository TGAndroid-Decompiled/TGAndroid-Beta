package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class o8d extends TLObject {
    public static o8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1445536993) {
            if (i != -1110810265) {
                if (i != 1648005024) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.match_codes = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (o8d) TLObject.TLdeserialize("UrlAuthResult", tLObject, inputSerializedData, i, z);
    }
}
