package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jgc implements qeb {
    public final TLRPC.InputStickerSet a;
    public final ogc b;

    public jgc(ogc ogcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = ogcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        ogc ogcVar = this.b;
        lg9 adapter = ogcVar.n.getAdapter();
        ngc ngcVar = ogcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == ngcVar) {
            while (i < ngcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) ngcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    ngcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        afb afbVar = ogcVar.w;
        ArrayList arrayList = afbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                afbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
