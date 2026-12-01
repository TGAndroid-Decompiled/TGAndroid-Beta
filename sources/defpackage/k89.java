package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class k89 implements hb9 {
    public final byte a;
    public final Object b;

    public k89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        q5c q5cVar = (q5c) this.b;
        ArrayList arrayList = q5cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            n5c n5cVar = (n5c) arrayList.get(i);
            long j = n5cVar.a;
            if (j != 0) {
                if (q5cVar.V == j) {
                    j = 0;
                }
                q5cVar.V = j;
            } else {
                if (n5cVar.b.equals(q5cVar.W)) {
                    bool = null;
                } else {
                    bool = n5cVar.b;
                }
                q5cVar.W = bool;
            }
            gl.e0(q5cVar.S, new e5c((byte) 0));
            q5cVar.l(false);
            q5cVar.n();
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k89.c(int, android.view.View):void");
    }
}
