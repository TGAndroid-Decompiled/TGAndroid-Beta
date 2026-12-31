package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qvc extends TLObject {
    public static qvc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1783830449:
                tLObject = new TLObject();
                break;
            case -336796051:
                tLObject = new TLObject();
                break;
            case 1069099867:
                tLObject = new TLObject();
                break;
            case 1689466081:
                tLObject = new xvc();
                break;
            default:
                tLObject = null;
                break;
        }
        return (qvc) TLObject.TLdeserialize("ShareTheme", tLObject, inputSerializedData, i, z);
    }
}
