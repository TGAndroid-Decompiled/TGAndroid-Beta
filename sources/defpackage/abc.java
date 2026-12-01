package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class abc implements r9b {
    public final TLRPC.InputStickerSet a;
    public final fbc b;

    public abc(fbc fbcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = fbcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        fbc fbcVar = this.b;
        bc9 adapter = fbcVar.n.getAdapter();
        ebc ebcVar = fbcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == ebcVar) {
            while (i < ebcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) ebcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    ebcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        aab aabVar = fbcVar.w;
        ArrayList arrayList = aabVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                aabVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
