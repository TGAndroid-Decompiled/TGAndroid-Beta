package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class vfd extends TLObject {
    public static vfd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2097560905) {
            if (i != 1024677616) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.messages = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (vfd) TLObject.TLdeserialize("payments.StarGiftOnchainSalePayload", tLObject, inputSerializedData, i, z);
    }
}
