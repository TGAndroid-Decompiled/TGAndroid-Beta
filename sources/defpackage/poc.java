package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class poc extends TLObject {
    public static poc a(InputSerializedData inputSerializedData, int i, boolean z) {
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
                tLObject = new woc();
                break;
            default:
                tLObject = null;
                break;
        }
        return (poc) TLObject.TLdeserialize("ShareTheme", tLObject, inputSerializedData, i, z);
    }
}
