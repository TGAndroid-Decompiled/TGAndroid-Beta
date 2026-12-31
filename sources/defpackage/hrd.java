package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class hrd extends TLObject {
    public static hrd a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (hrd) TLObject.TLdeserialize("payments.StarGiftOnchainSalePayload", tLObject, inputSerializedData, i, z);
    }
}
