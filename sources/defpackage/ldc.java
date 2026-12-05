package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ldc implements xbb {
    public final TLRPC.InputStickerSet a;
    public final qdc b;

    public ldc(qdc qdcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = qdcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        qdc qdcVar = this.b;
        yd9 adapter = qdcVar.n.getAdapter();
        pdc pdcVar = qdcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == pdcVar) {
            while (i < pdcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) pdcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    pdcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        gcb gcbVar = qdcVar.w;
        ArrayList arrayList = gcbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                gcbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
