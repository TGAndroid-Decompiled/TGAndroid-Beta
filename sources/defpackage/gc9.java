package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gc9 implements rf9 {
    public final byte a;
    public final Object b;

    public gc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        sac sacVar = (sac) this.b;
        ArrayList arrayList = sacVar.U;
        if (i >= 0 && i < arrayList.size()) {
            pac pacVar = (pac) arrayList.get(i);
            long j = pacVar.a;
            if (j != 0) {
                if (sacVar.V == j) {
                    j = 0;
                }
                sacVar.V = j;
            } else {
                if (pacVar.b.equals(sacVar.W)) {
                    bool = null;
                } else {
                    bool = pacVar.b;
                }
                sacVar.W = bool;
            }
            bm.e0(sacVar.S, new ajc((byte) 1));
            sacVar.l(false);
            sacVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        kgc kgcVar = (kgc) this.b;
        ig9 adapter = kgcVar.n.getAdapter();
        xeb xebVar = kgcVar.w;
        if (adapter == xebVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) xebVar.L.get(i);
        } else {
            jgc jgcVar = kgcVar.s;
            if (i < jgcVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) jgcVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            kgcVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc9.c(int, android.view.View):void");
    }
}
