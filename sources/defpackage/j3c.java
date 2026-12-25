package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class j3c implements c6a, r28 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public j3c(int i, boolean z) {
        this.a = i;
        this.b = z;
        v28.f(i).a(this, v28.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        h3c h3cVar = (h3c) this.c.get(Long.valueOf(j));
        if (!this.d && h3cVar != null && !h3cVar.e) {
            e(h3cVar);
            h3cVar.b = Math.max(h3cVar.b, j2 + j3);
            mk4.I(this.a).p(file.getAbsolutePath(), this.b, h3cVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        h3c h3cVar = (h3c) this.c.get(Long.valueOf(j));
        if (!this.d && h3cVar != null && !h3cVar.e) {
            e(h3cVar);
            h3cVar.b = Math.max(h3cVar.b, j2);
            h3cVar.c = j2;
            mk4.I(this.a).p(file.getAbsolutePath(), this.b, h3cVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        h3c h3cVar = (h3c) this.c.remove(Long.valueOf(j));
        if (h3cVar == null) {
            return;
        }
        h3cVar.e = true;
        if (h3cVar.d) {
            mk4.I(this.a).b(h3cVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        v28.f(this.a).n(this, v28.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                h3c h3cVar = (h3c) it.next();
                if (h3cVar.d && !h3cVar.e) {
                    mk4.I(this.a).b(h3cVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3c.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(h3c h3cVar) {
        if (h3cVar.d) {
            return;
        }
        h3cVar.d = true;
        mk4.I(this.a).j0(h3cVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
