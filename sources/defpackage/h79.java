package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class h79 implements fa9 {
    public final byte a;
    public final Object b;

    public h79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        l4c l4cVar = (l4c) this.b;
        ArrayList arrayList = l4cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            i4c i4cVar = (i4c) arrayList.get(i);
            long j = i4cVar.a;
            if (j != 0) {
                if (l4cVar.V == j) {
                    j = 0;
                }
                l4cVar.V = j;
            } else {
                if (i4cVar.b.equals(l4cVar.W)) {
                    bool = null;
                } else {
                    bool = i4cVar.b;
                }
                l4cVar.W = bool;
            }
            hl.e0(l4cVar.S, new z3c((byte) 0));
            l4cVar.l(false);
            l4cVar.n();
        }
    }

    @Override
    public final void d(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h79.d(int, android.view.View):void");
    }
}
