package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public abstract class ekc extends TLObject {
    public boolean checkbox;
    public boolean checked;
    public int flags;
    public String num;
    public int value;

    public static ekc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fkcVar;
        switch (i) {
            case -1879910928:
                fkcVar = new fkc();
                break;
            case -1730311882:
                fkcVar = new TL_iv.TL_pageListOrderedItemBlocks_layer226();
                break;
            case 352522633:
                fkcVar = new TLObject();
                break;
            case 1577484359:
                fkcVar = new TL_iv.TL_pageListOrderedItemText_layer226();
                break;
            default:
                fkcVar = null;
                break;
        }
        return (ekc) TLObject.TLdeserialize("PageListOrderedItem", fkcVar, inputSerializedData, i, z);
    }
}
