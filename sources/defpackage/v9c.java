package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v9c implements n8b {
    public final TLRPC.InputStickerSet a;
    public final aac b;

    public v9c(aac aacVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = aacVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        aac aacVar = this.b;
        xa9 adapter = aacVar.n.getAdapter();
        z9c z9cVar = aacVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == z9cVar) {
            while (i < z9cVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) z9cVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    z9cVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        w8b w8bVar = aacVar.w;
        ArrayList arrayList = w8bVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                w8bVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
