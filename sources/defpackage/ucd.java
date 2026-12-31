package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ucd extends TLObject {
    public int flags;

    public static ucd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        bdd bddVar;
        switch (i) {
            case -1818605967:
                bddVar = new TLObject();
                break;
            case -814781000:
                bddVar = new TLObject();
                break;
            case 29770178:
                bddVar = new TLObject();
                break;
            case 55150251:
                bddVar = new TLRPC.TL_webPageAttributeStarGiftAuction_layer219();
                break;
            case 781501415:
                bddVar = new TLObject();
                break;
            case 835375875:
                ?? tLObject = new TLObject();
                tLObject.icons = new ArrayList<>();
                bddVar = tLObject;
                break;
            case 1355547603:
                ?? tLObject2 = new TLObject();
                tLObject2.stickers = new ArrayList<>();
                bddVar = tLObject2;
                break;
            case 1421174295:
                bddVar = new bdd();
                break;
            case 2005007896:
                bddVar = new TLObject();
                break;
            default:
                bddVar = null;
                break;
        }
        return (ucd) TLObject.TLdeserialize("WebPageAttribute", bddVar, inputSerializedData, i, z);
    }
}
