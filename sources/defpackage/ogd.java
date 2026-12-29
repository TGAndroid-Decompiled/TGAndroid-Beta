package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ogd extends TLObject {
    public int date;
    public d2c file;

    public static ogd a(InputSerializedData inputSerializedData, int i, boolean z) {
        pgd pgdVar;
        if (i != -1802240206) {
            if (i != 1443858741) {
                pgdVar = null;
            } else {
                pgdVar = new pgd((byte) 1);
            }
        } else {
            pgdVar = new pgd((byte) 0);
        }
        return (ogd) TLObject.TLdeserialize("messages.SentEncryptedMessage", pgdVar, inputSerializedData, i, z);
    }
}
