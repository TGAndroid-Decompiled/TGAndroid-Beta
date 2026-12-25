package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vpc implements hnb {
    public final TLRPC.InputStickerSet a;
    public final aqc b;

    public vpc(aqc aqcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = aqcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        aqc aqcVar = this.b;
        zn9 adapter = aqcVar.n.getAdapter();
        zpc zpcVar = aqcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == zpcVar) {
            while (i < zpcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) zpcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    zpcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        qnb qnbVar = aqcVar.w;
        ArrayList arrayList = qnbVar.I;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                qnbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
