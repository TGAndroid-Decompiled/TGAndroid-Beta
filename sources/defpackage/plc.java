package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class plc extends TLObject {
    public String slug;

    public static plc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2048646399:
                tLObject = new TLObject();
                break;
            case -1615072777:
                tLObject = new TLObject();
                break;
            case -527056480:
                tLObject = new rlc((byte) 0);
                break;
            case -84416311:
                tLObject = new TLObject();
                break;
            case 1471006352:
                tLObject = new rlc((byte) 1);
                break;
            default:
                tLObject = null;
                break;
        }
        return (plc) TLObject.TLdeserialize("PhoneCallDiscardReason", tLObject, inputSerializedData, i, z);
    }
}
