package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class avb extends TLObject {
    public static avb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -445792507) {
            if (i != 795199716) {
                if (i != 1363483106) {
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
        return (avb) TLObject.TLdeserialize("DialogPeer", tLObject, inputSerializedData, i, z);
    }
}
