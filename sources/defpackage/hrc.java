package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class hrc extends TLObject {
    public static hrc a(InputSerializedData inputSerializedData, int i, boolean z) {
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
                tLObject = new orc();
                break;
            default:
                tLObject = null;
                break;
        }
        return (hrc) TLObject.TLdeserialize("ShareTheme", tLObject, inputSerializedData, i, z);
    }
}
