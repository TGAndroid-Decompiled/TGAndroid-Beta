package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class dbc extends TLObject {
    public static dbc a(InputSerializedData inputSerializedData, int i, boolean z) {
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
                tLObject = new gbc();
                break;
            case 369444042:
                tLObject = new hbc();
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
                tLObject = new kbc();
                break;
            default:
                tLObject = null;
                break;
        }
        return (dbc) TLObject.TLdeserialize("InputStorePaymentPurpose", tLObject, inputSerializedData, i, z);
    }
}
