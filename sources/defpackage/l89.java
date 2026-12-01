package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class l89 implements ib9 {
    public final byte a;
    public final Object b;

    public l89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        s5c s5cVar = (s5c) this.b;
        ArrayList arrayList = s5cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            p5c p5cVar = (p5c) arrayList.get(i);
            long j = p5cVar.a;
            if (j != 0) {
                if (s5cVar.V == j) {
                    j = 0;
                }
                s5cVar.V = j;
            } else {
                if (p5cVar.b.equals(s5cVar.W)) {
                    bool = null;
                } else {
                    bool = p5cVar.b;
                }
                s5cVar.W = bool;
            }
            gl.e0(s5cVar.S, new g5c((byte) 0));
            s5cVar.l(false);
            s5cVar.n();
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l89.c(int, android.view.View):void");
    }
}
