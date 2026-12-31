package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class hwc extends TLObject {
    public String name;
    public nwc rarity;

    public static hwc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject uwcVar;
        switch (i) {
            case -1809377438:
                uwcVar = new uwc((byte) 0);
                break;
            case -1624963868:
                uwcVar = new TLObject();
                break;
            case -1070837941:
                uwcVar = new TLObject();
                break;
            case -650279524:
                uwcVar = new uwc((byte) 1);
                break;
            case -524291476:
                uwcVar = new TLObject();
                break;
            case 330104601:
                uwcVar = new TLObject();
                break;
            case 970559507:
                uwcVar = new TLObject();
                break;
            case 1315997162:
                uwcVar = new TLObject();
                break;
            case 1448235490:
                uwcVar = new TLObject();
                break;
            default:
                uwcVar = null;
                break;
        }
        return (hwc) TLObject.TLdeserialize("StarGiftAttribute", uwcVar, inputSerializedData, i, z);
    }
}
