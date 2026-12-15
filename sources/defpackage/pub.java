package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class pub implements fy9, qv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public pub(int i, boolean z) {
        this.a = i;
        this.b = z;
        uv7.f(i).a(this, uv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        nub nubVar = (nub) this.c.get(Long.valueOf(j));
        if (!this.d && nubVar != null && !nubVar.e) {
            e(nubVar);
            nubVar.b = Math.max(nubVar.b, j2 + j3);
            xf4.H(this.a).o(file.getAbsolutePath(), this.b, nubVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        nub nubVar = (nub) this.c.get(Long.valueOf(j));
        if (!this.d && nubVar != null && !nubVar.e) {
            e(nubVar);
            nubVar.b = Math.max(nubVar.b, j2);
            nubVar.c = j2;
            xf4.H(this.a).o(file.getAbsolutePath(), this.b, nubVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        nub nubVar = (nub) this.c.remove(Long.valueOf(j));
        if (nubVar == null) {
            return;
        }
        nubVar.e = true;
        if (nubVar.d) {
            xf4.H(this.a).b(nubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        uv7.f(this.a).n(this, uv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                nub nubVar = (nub) it.next();
                if (nubVar.d && !nubVar.e) {
                    xf4.H(this.a).b(nubVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pub.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(nub nubVar) {
        if (nubVar.d) {
            return;
        }
        nubVar.d = true;
        xf4.H(this.a).i0(nubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
