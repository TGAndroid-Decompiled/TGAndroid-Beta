package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class gfe implements uv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public gfe(int i, boolean z) {
        this.a = i;
        this.b = z;
        yv7.f(i).a(this, yv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        ffe ffeVar = (ffe) this.c.get(Long.valueOf(j));
        if (!this.d && ffeVar != null && !ffeVar.e) {
            e(ffeVar);
            ffeVar.b = Math.max(ffeVar.b, j2 + j3);
            og4.I(this.a).p(file.getAbsolutePath(), this.b, ffeVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        ffe ffeVar = (ffe) this.c.get(Long.valueOf(j));
        if (!this.d && ffeVar != null && !ffeVar.e) {
            e(ffeVar);
            ffeVar.b = Math.max(ffeVar.b, j2);
            ffeVar.c = j2;
            og4.I(this.a).p(file.getAbsolutePath(), this.b, ffeVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        ffe ffeVar = (ffe) this.c.remove(Long.valueOf(j));
        if (ffeVar == null) {
            return;
        }
        ffeVar.e = true;
        if (ffeVar.d) {
            og4.I(this.a).b(ffeVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        yv7.f(this.a).n(this, yv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                ffe ffeVar = (ffe) it.next();
                if (ffeVar.d && !ffeVar.e) {
                    og4.I(this.a).b(ffeVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfe.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(ffe ffeVar) {
        if (ffeVar.d) {
            return;
        }
        ffeVar.d = true;
        og4.I(this.a).j0(ffeVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
