package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class dpd extends TLObject {
    public rzc set;
    public ArrayList<qzc> packs = new ArrayList<>();
    public ArrayList<pzc> keywords = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static dpd a(InputSerializedData inputSerializedData, int i, boolean z) {
        dpd dpdVar;
        if (i != -1240849242) {
            if (i != -738646805) {
                if (i != 1846886166) {
                    dpdVar = null;
                } else {
                    dpdVar = new dpd();
                }
            } else {
                dpdVar = new dpd();
            }
        } else {
            dpdVar = new dpd();
            dpdVar.keywords = new ArrayList<>();
        }
        return (dpd) TLObject.TLdeserialize("messages.StickerSet", dpdVar, inputSerializedData, i, z);
    }
}
