package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class szc extends TLObject {
    public TLRPC.Document cover;
    public ArrayList<TLRPC.Document> covers = new ArrayList<>();
    public rzc set;

    public static szc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case 451763941:
                uzc uzcVar = new uzc();
                uzcVar.keywords = new ArrayList<>();
                tLObject = uzcVar;
                break;
            case 872932635:
                tLObject = new szc();
                break;
            case 1087454222:
                tLObject = new uzc();
                break;
            case 1678812626:
                tLObject = new szc();
                break;
            case 2008112412:
                tLObject = new szc();
                break;
            default:
                tLObject = null;
                break;
        }
        return (szc) TLObject.TLdeserialize("StickerSetCovered", tLObject, inputSerializedData, i, z);
    }
}
