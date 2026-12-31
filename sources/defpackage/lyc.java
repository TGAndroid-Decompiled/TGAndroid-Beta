package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class lyc extends TLObject {
    public bnc peer;

    public static lyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1779253276:
                tLObject = new TLObject();
                break;
            case -1269320843:
                tLObject = new TLObject();
                break;
            case -670195363:
                tLObject = new TLObject();
                break;
            case -382740222:
                tLObject = new TLObject();
                break;
            case -110658899:
                tLObject = new TLObject();
                break;
            case 621656824:
                tLObject = new TLObject();
                break;
            case 1617438738:
                tLObject = new TLObject();
                break;
            case 2069236235:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (lyc) TLObject.TLdeserialize("StarsTransactionPeer", tLObject, inputSerializedData, i, z);
    }
}
