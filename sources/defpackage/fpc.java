package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public abstract class fpc extends TLObject {
    public String name;
    public lpc rarity;

    public static fpc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject stargiftattributebackdrop_layer202;
        switch (i) {
            case -1809377438:
                stargiftattributebackdrop_layer202 = new TL_stars.starGiftAttributeBackdrop_layer202();
                break;
            case -1624963868:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            case -1070837941:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            case -650279524:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            case -524291476:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            case 330104601:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            case 970559507:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            case 1315997162:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            case 1448235490:
                stargiftattributebackdrop_layer202 = new TLObject();
                break;
            default:
                stargiftattributebackdrop_layer202 = null;
                break;
        }
        return (fpc) TLObject.TLdeserialize("StarGiftAttribute", stargiftattributebackdrop_layer202, inputSerializedData, i, z);
    }
}
