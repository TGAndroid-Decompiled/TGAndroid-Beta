package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class dtb extends TLObject {
    public static dtb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1008731132) {
            if (i != 878246344) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.theme_settings = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (dtb) TLObject.TLdeserialize("ChatTheme", tLObject, inputSerializedData, i, z);
    }
}
