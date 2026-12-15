package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fgc implements neb {
    public final TLRPC.InputStickerSet a;
    public final kgc b;

    public fgc(kgc kgcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = kgcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        kgc kgcVar = this.b;
        ig9 adapter = kgcVar.n.getAdapter();
        jgc jgcVar = kgcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == jgcVar) {
            while (i < jgcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) jgcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    jgcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        xeb xebVar = kgcVar.w;
        ArrayList arrayList = xebVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                xebVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
