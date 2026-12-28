package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class udd extends TLObject {
    public int date;
    public mzb file;

    public static udd a(InputSerializedData inputSerializedData, int i, boolean z) {
        vdd vddVar;
        if (i != -1802240206) {
            if (i != 1443858741) {
                vddVar = null;
            } else {
                vddVar = new vdd((byte) 1);
            }
        } else {
            vddVar = new vdd((byte) 0);
        }
        return (udd) TLObject.TLdeserialize("messages.SentEncryptedMessage", vddVar, inputSerializedData, i, z);
    }
}
