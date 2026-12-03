package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class c99 implements zb9 {
    public final byte a;
    public final Object b;

    public c99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        k6c k6cVar = (k6c) this.b;
        ArrayList arrayList = k6cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            h6c h6cVar = (h6c) arrayList.get(i);
            long j = h6cVar.a;
            if (j != 0) {
                if (k6cVar.V == j) {
                    j = 0;
                }
                k6cVar.V = j;
            } else {
                if (h6cVar.b.equals(k6cVar.W)) {
                    bool = null;
                } else {
                    bool = h6cVar.b;
                }
                k6cVar.W = bool;
            }
            ol.e0(k6cVar.S, new y5c((byte) 0));
            k6cVar.l(false);
            k6cVar.n();
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c99.c(int, android.view.View):void");
    }
}
