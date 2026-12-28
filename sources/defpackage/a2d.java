package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class a2d extends TLObject {
    public static a2d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1782238101) {
            if (i != -1665551636) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (a2d) TLObject.TLdeserialize("WalletState", tLObject, inputSerializedData, i, z);
    }
}
