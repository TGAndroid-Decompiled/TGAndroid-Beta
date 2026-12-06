package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qdc implements gcb {
    public final TLRPC.InputStickerSet a;
    public final vdc b;

    public qdc(vdc vdcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = vdcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        vdc vdcVar = this.b;
        ie9 adapter = vdcVar.n.getAdapter();
        udc udcVar = vdcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == udcVar) {
            while (i < udcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) udcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    udcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        pcb pcbVar = vdcVar.w;
        ArrayList arrayList = pcbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                pcbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
