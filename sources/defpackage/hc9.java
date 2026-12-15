package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hc9 implements sf9 {
    public final byte a;
    public final Object b;

    public hc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        uac uacVar = (uac) this.b;
        ArrayList arrayList = uacVar.U;
        if (i >= 0 && i < arrayList.size()) {
            rac racVar = (rac) arrayList.get(i);
            long j = racVar.a;
            if (j != 0) {
                if (uacVar.V == j) {
                    j = 0;
                }
                uacVar.V = j;
            } else {
                if (racVar.b.equals(uacVar.W)) {
                    bool = null;
                } else {
                    bool = racVar.b;
                }
                uacVar.W = bool;
            }
            bm.e0(uacVar.S, new cjc((byte) 1));
            uacVar.l(false);
            uacVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        mgc mgcVar = (mgc) this.b;
        jg9 adapter = mgcVar.n.getAdapter();
        yeb yebVar = mgcVar.w;
        if (adapter == yebVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) yebVar.L.get(i);
        } else {
            lgc lgcVar = mgcVar.s;
            if (i < lgcVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) lgcVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            mgcVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc9.c(int, android.view.View):void");
    }
}
