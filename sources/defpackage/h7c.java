package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class h7c extends TLObject {
    public static h7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1502273946:
                tLObject = new TLObject();
                break;
            case -572715178:
                tLObject = new TLObject();
                break;
            case -106780981:
                tLObject = new TLObject();
                break;
            case -75955309:
                tLObject = new k7c();
                break;
            case 369444042:
                tLObject = new l7c();
                break;
            case 494149367:
                tLObject = new TLObject();
                break;
            case 1069645911:
                tLObject = new TLObject();
                break;
            case 1634697192:
                tLObject = new TLObject();
                break;
            case 1964968186:
                tLObject = new o7c();
                break;
            default:
                tLObject = null;
                break;
        }
        return (h7c) TLObject.TLdeserialize("InputStorePaymentPurpose", tLObject, inputSerializedData, i, z);
    }
}
