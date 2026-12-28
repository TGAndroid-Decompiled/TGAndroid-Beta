package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class m8c extends TLObject {
    public static m8c a(InputSerializedData inputSerializedData, int i, boolean z) {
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
                tLObject = new p8c();
                break;
            case 369444042:
                tLObject = new q8c();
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
                tLObject = new t8c();
                break;
            default:
                tLObject = null;
                break;
        }
        return (m8c) TLObject.TLdeserialize("InputStorePaymentPurpose", tLObject, inputSerializedData, i, z);
    }
}
