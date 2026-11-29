package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u59 implements i99 {
    public final byte a;
    public final Object b;

    public u59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        o3c o3cVar = (o3c) this.b;
        ArrayList arrayList = o3cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            l3c l3cVar = (l3c) arrayList.get(i);
            long j = l3cVar.a;
            if (j != 0) {
                if (o3cVar.V == j) {
                    j = 0;
                }
                o3cVar.V = j;
            } else {
                if (l3cVar.b.equals(o3cVar.W)) {
                    bool = null;
                } else {
                    bool = l3cVar.b;
                }
                o3cVar.W = bool;
            }
            hm.d0(o3cVar.S, new c3c((byte) 0));
            o3cVar.l(false);
            o3cVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        e9c e9cVar = (e9c) this.b;
        aa9 adapter = e9cVar.n.getAdapter();
        w7b w7bVar = e9cVar.w;
        if (adapter == w7bVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) w7bVar.L.get(i);
        } else {
            d9c d9cVar = e9cVar.s;
            if (i < d9cVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) d9cVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            e9cVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void d(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u59.d(int, android.view.View):void");
    }
}
