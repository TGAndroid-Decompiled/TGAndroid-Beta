package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class nub implements dy9, ov7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public nub(int i, boolean z) {
        this.a = i;
        this.b = z;
        sv7.f(i).a(this, sv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        lub lubVar = (lub) this.c.get(Long.valueOf(j));
        if (!this.d && lubVar != null && !lubVar.e) {
            e(lubVar);
            lubVar.b = Math.max(lubVar.b, j2 + j3);
            xf4.H(this.a).o(file.getAbsolutePath(), this.b, lubVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        lub lubVar = (lub) this.c.get(Long.valueOf(j));
        if (!this.d && lubVar != null && !lubVar.e) {
            e(lubVar);
            lubVar.b = Math.max(lubVar.b, j2);
            lubVar.c = j2;
            xf4.H(this.a).o(file.getAbsolutePath(), this.b, lubVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        lub lubVar = (lub) this.c.remove(Long.valueOf(j));
        if (lubVar == null) {
            return;
        }
        lubVar.e = true;
        if (lubVar.d) {
            xf4.H(this.a).b(lubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        sv7.f(this.a).n(this, sv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                lub lubVar = (lub) it.next();
                if (lubVar.d && !lubVar.e) {
                    xf4.H(this.a).b(lubVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nub.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(lub lubVar) {
        if (lubVar.d) {
            return;
        }
        lubVar.d = true;
        xf4.H(this.a).i0(lubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
