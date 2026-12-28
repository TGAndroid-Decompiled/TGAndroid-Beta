package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class efc extends TLObject {
    public String attachPath;
    public float downloadProgress;
    public float uploadProgress;

    public static efc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1386050360) {
            if (i != -297296796) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (efc) TLObject.TLdeserialize("MessageExtendedMedia", tLObject, inputSerializedData, i, z);
    }
}
