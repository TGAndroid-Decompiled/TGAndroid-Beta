package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class b69 implements z89 {
    public final byte a;
    public final Object b;

    public b69(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        e3c e3cVar = (e3c) this.b;
        ArrayList arrayList = e3cVar.U;
        if (i >= 0 && i < arrayList.size()) {
            b3c b3cVar = (b3c) arrayList.get(i);
            long j = b3cVar.a;
            if (j != 0) {
                if (e3cVar.V == j) {
                    j = 0;
                }
                e3cVar.V = j;
            } else {
                if (b3cVar.b.equals(e3cVar.W)) {
                    bool = null;
                } else {
                    bool = b3cVar.b;
                }
                e3cVar.W = bool;
            }
            gl.e0(e3cVar.S, new s2c((byte) 0));
            e3cVar.l(false);
            e3cVar.n();
        }
    }

    @Override
    public final void e(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b69.e(int, android.view.View):void");
    }
}
