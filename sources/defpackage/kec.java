package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kec implements ddb {
    public final TLRPC.InputStickerSet a;
    public final pec b;

    public kec(pec pecVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = pecVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        pec pecVar = this.b;
        mf9 adapter = pecVar.n.getAdapter();
        oec oecVar = pecVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == oecVar) {
            while (i < oecVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oecVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    oecVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        mdb mdbVar = pecVar.w;
        ArrayList arrayList = mdbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                mdbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
