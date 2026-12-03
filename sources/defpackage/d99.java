package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class d99 implements ac9 {
    public final byte a;
    public final Object b;

    public d99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        l6c l6cVar = (l6c) this.b;
        ArrayList arrayList = l6cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            i6c i6cVar = (i6c) arrayList.get(i);
            long j = i6cVar.a;
            if (j != 0) {
                if (l6cVar.V == j) {
                    j = 0;
                }
                l6cVar.V = j;
            } else {
                if (i6cVar.b.equals(l6cVar.W)) {
                    bool = null;
                } else {
                    bool = i6cVar.b;
                }
                l6cVar.W = bool;
            }
            pl.e0(l6cVar.S, new z5c((byte) 0));
            l6cVar.l(false);
            l6cVar.n();
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d99.c(int, android.view.View):void");
    }
}
