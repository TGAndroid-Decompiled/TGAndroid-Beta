package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class jnc extends TLObject {
    public int date;
    public TLRPC.EncryptedFile file;

    public static jnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1802240206) {
            if (i != 1443858741) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (jnc) TLObject.TLdeserialize("messages.SentEncryptedMessage", tLObject, inputSerializedData, i, z);
    }
}
