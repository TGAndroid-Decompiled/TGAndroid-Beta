package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hgc implements oeb {
    public final TLRPC.InputStickerSet a;
    public final mgc b;

    public hgc(mgc mgcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = mgcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        mgc mgcVar = this.b;
        jg9 adapter = mgcVar.n.getAdapter();
        lgc lgcVar = mgcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == lgcVar) {
            while (i < lgcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) lgcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    lgcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        yeb yebVar = mgcVar.w;
        ArrayList arrayList = yebVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                yebVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
