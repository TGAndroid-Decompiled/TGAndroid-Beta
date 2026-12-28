package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class bnc extends TLObject {
    public static bnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2103600678) {
            if (i != 41187252) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.types = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (bnc) TLObject.TLdeserialize("SecureRequiredType", tLObject, inputSerializedData, i, z);
    }
}
