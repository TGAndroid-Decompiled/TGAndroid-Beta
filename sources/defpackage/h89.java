package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class h89 implements eb9 {
    public final byte a;
    public final Object b;

    public h89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        n5c n5cVar = (n5c) this.b;
        ArrayList arrayList = n5cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            k5c k5cVar = (k5c) arrayList.get(i);
            long j = k5cVar.a;
            if (j != 0) {
                if (n5cVar.V == j) {
                    j = 0;
                }
                n5cVar.V = j;
            } else {
                if (k5cVar.b.equals(n5cVar.W)) {
                    bool = null;
                } else {
                    bool = k5cVar.b;
                }
                n5cVar.W = bool;
            }
            gl.e0(n5cVar.S, new b5c((byte) 0));
            n5cVar.l(false);
            n5cVar.n();
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h89.c(int, android.view.View):void");
    }
}
