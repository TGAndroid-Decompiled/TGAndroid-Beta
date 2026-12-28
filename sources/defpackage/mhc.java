package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public abstract class mhc extends TLObject {
    public boolean checkbox;
    public boolean checked;
    public int flags;
    public String num;
    public int value;

    public static mhc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nhcVar;
        switch (i) {
            case -1879910928:
                nhcVar = new nhc();
                break;
            case -1730311882:
                nhcVar = new TL_iv.TL_pageListOrderedItemBlocks_layer226();
                break;
            case 352522633:
                nhcVar = new TLObject();
                break;
            case 1577484359:
                nhcVar = new TL_iv.TL_pageListOrderedItemText_layer226();
                break;
            default:
                nhcVar = null;
                break;
        }
        return (mhc) TLObject.TLdeserialize("PageListOrderedItem", nhcVar, inputSerializedData, i, z);
    }
}
