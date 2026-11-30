package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o8c implements g7b {
    public final TLRPC.InputStickerSet a;
    public final t8c b;

    public o8c(t8c t8cVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = t8cVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        t8c t8cVar = this.b;
        r99 adapter = t8cVar.n.getAdapter();
        s8c s8cVar = t8cVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == s8cVar) {
            while (i < s8cVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) s8cVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    s8cVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        p7b p7bVar = t8cVar.w;
        ArrayList arrayList = p7bVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                p7bVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
