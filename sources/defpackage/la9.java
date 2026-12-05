package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class la9 implements hd9 {
    public final byte a;
    public final Object b;

    public la9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        z7c z7cVar = (z7c) this.b;
        ArrayList arrayList = z7cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            w7c w7cVar = (w7c) arrayList.get(i);
            long j = w7cVar.a;
            if (j != 0) {
                if (z7cVar.V == j) {
                    j = 0;
                }
                z7cVar.V = j;
            } else {
                if (w7cVar.b.equals(z7cVar.W)) {
                    bool = null;
                } else {
                    bool = w7cVar.b;
                }
                z7cVar.W = bool;
            }
            pl.e0(z7cVar.S, new n7c((byte) 0));
            z7cVar.l(false);
            z7cVar.n();
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la9.c(int, android.view.View):void");
    }
}
