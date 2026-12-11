package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cb9 implements me9 {
    public final byte a;
    public final Object b;

    public cb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        s8c s8cVar = (s8c) this.b;
        ArrayList arrayList = s8cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            p8c p8cVar = (p8c) arrayList.get(i);
            long j = p8cVar.a;
            if (j != 0) {
                if (s8cVar.V == j) {
                    j = 0;
                }
                s8cVar.V = j;
            } else {
                if (p8cVar.b.equals(s8cVar.W)) {
                    bool = null;
                } else {
                    bool = p8cVar.b;
                }
                s8cVar.W = bool;
            }
            am.e0(s8cVar.S, new ahc((byte) 1));
            s8cVar.l(false);
            s8cVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        kec kecVar = (kec) this.b;
        df9 adapter = kecVar.n.getAdapter();
        hdb hdbVar = kecVar.w;
        if (adapter == hdbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) hdbVar.L.get(i);
        } else {
            jec jecVar = kecVar.s;
            if (i < jecVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) jecVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            kecVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void d(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb9.d(int, android.view.View):void");
    }
}
