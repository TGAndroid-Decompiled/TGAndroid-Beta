package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class fqb implements qu9, as7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public fqb(int i, boolean z) {
        this.a = i;
        this.b = z;
        es7.f(i).a(this, es7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        dqb dqbVar = (dqb) this.c.get(Long.valueOf(j));
        if (!this.d && dqbVar != null && !dqbVar.e) {
            e(dqbVar);
            dqbVar.b = Math.max(dqbVar.b, j2 + j3);
            qe4.H(this.a).o(file.getAbsolutePath(), this.b, dqbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        dqb dqbVar = (dqb) this.c.get(Long.valueOf(j));
        if (!this.d && dqbVar != null && !dqbVar.e) {
            e(dqbVar);
            dqbVar.b = Math.max(dqbVar.b, j2);
            dqbVar.c = j2;
            qe4.H(this.a).o(file.getAbsolutePath(), this.b, dqbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        dqb dqbVar = (dqb) this.c.remove(Long.valueOf(j));
        if (dqbVar == null) {
            return;
        }
        dqbVar.e = true;
        if (dqbVar.d) {
            qe4.H(this.a).b(dqbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        es7.f(this.a).n(this, es7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                dqb dqbVar = (dqb) it.next();
                if (dqbVar.d && !dqbVar.e) {
                    qe4.H(this.a).b(dqbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(dqb dqbVar) {
        if (dqbVar.d) {
            return;
        }
        dqbVar.d = true;
        qe4.H(this.a).i0(dqbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
