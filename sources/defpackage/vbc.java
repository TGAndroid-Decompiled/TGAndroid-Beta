package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vbc implements kab {
    public final TLRPC.InputStickerSet a;
    public final acc b;

    public vbc(acc accVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = accVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        acc accVar = this.b;
        rc9 adapter = accVar.n.getAdapter();
        zbc zbcVar = accVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == zbcVar) {
            while (i < zbcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) zbcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    zbcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        tab tabVar = accVar.w;
        ArrayList arrayList = tabVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                tabVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
