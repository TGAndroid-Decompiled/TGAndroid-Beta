package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qzb extends TLObject {
    public byte[] bytes;
    public int chat_id;
    public int date;
    public mzb file;

    public static qzb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -317144808) {
            if (i != 594758406) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (qzb) TLObject.TLdeserialize("EncryptedMessage", tLObject, inputSerializedData, i, z);
    }
}
