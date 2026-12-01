package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dbc implements s9b {
    public final TLRPC.InputStickerSet a;
    public final ibc b;

    public dbc(ibc ibcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = ibcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        ibc ibcVar = this.b;
        cc9 adapter = ibcVar.n.getAdapter();
        hbc hbcVar = ibcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == hbcVar) {
            while (i < hbcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) hbcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    hbcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        bab babVar = ibcVar.w;
        ArrayList arrayList = babVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                babVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
