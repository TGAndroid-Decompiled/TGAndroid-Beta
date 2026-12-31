package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class emc extends TLObject {
    public boolean checkbox;
    public boolean checked;
    public int flags;
    public String num;
    public int value;

    public static emc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fmcVar;
        switch (i) {
            case -1879910928:
                fmcVar = new fmc();
                break;
            case -1730311882:
                fmcVar = new fmc();
                break;
            case 352522633:
                fmcVar = new TLObject();
                break;
            case 1577484359:
                fmcVar = new TLObject();
                break;
            default:
                fmcVar = null;
                break;
        }
        return (emc) TLObject.TLdeserialize("PageListOrderedItem", fmcVar, inputSerializedData, i, z);
    }
}
