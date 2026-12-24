package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class erc implements gob {
    public final TLRPC.InputStickerSet a;
    public final jrc b;

    public erc(jrc jrcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = jrcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        jrc jrcVar = this.b;
        zo9 adapter = jrcVar.n.getAdapter();
        irc ircVar = jrcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == ircVar) {
            while (i < ircVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) ircVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    ircVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        pob pobVar = jrcVar.w;
        ArrayList arrayList = pobVar.I;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                pobVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
