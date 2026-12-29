package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class l8d extends TLObject {
    public g8d next_type;
    public String phone_code_hash;
    public int timeout;
    public m8d type;

    public static l8d a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (l8d) TLObject.TLdeserialize("auth.SentCode", tLObject, inputSerializedData, i, z);
    }
}
