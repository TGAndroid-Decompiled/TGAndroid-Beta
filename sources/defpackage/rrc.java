package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rrc extends TLObject {
    public TLRPC.Document cover;
    public ArrayList<TLRPC.Document> covers = new ArrayList<>();
    public TLRPC.StickerSet set;

    public static rrc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stickerSetFullCovered_layer146;
        switch (i) {
            case 451763941:
                tL_stickerSetFullCovered_layer146 = new TLRPC.TL_stickerSetFullCovered_layer146();
                break;
            case 872932635:
                tL_stickerSetFullCovered_layer146 = new rrc();
                break;
            case 1087454222:
                tL_stickerSetFullCovered_layer146 = new trc();
                break;
            case 1678812626:
                tL_stickerSetFullCovered_layer146 = new rrc();
                break;
            case 2008112412:
                tL_stickerSetFullCovered_layer146 = new rrc();
                break;
            default:
                tL_stickerSetFullCovered_layer146 = null;
                break;
        }
        return (rrc) TLObject.TLdeserialize("StickerSetCovered", tL_stickerSetFullCovered_layer146, inputSerializedData, i, z);
    }
}
