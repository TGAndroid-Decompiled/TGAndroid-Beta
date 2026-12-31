package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ngd extends TLObject {
    public igd next_type;
    public String phone_code_hash;
    public int timeout;
    public ogd type;

    public static ngd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -125665601) {
            if (i != 596704836) {
                if (i != 1577067778) {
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
        return (ngd) TLObject.TLdeserialize("auth.SentCode", tLObject, inputSerializedData, i, z);
    }
}
