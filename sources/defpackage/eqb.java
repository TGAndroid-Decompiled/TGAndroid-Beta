package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class eqb implements pu9, zr7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public eqb(int i, boolean z) {
        this.a = i;
        this.b = z;
        ds7.f(i).a(this, ds7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        cqb cqbVar = (cqb) this.c.get(Long.valueOf(j));
        if (!this.d && cqbVar != null && !cqbVar.e) {
            e(cqbVar);
            cqbVar.b = Math.max(cqbVar.b, j2 + j3);
            pe4.H(this.a).o(file.getAbsolutePath(), this.b, cqbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        cqb cqbVar = (cqb) this.c.get(Long.valueOf(j));
        if (!this.d && cqbVar != null && !cqbVar.e) {
            e(cqbVar);
            cqbVar.b = Math.max(cqbVar.b, j2);
            cqbVar.c = j2;
            pe4.H(this.a).o(file.getAbsolutePath(), this.b, cqbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        cqb cqbVar = (cqb) this.c.remove(Long.valueOf(j));
        if (cqbVar == null) {
            return;
        }
        cqbVar.e = true;
        if (cqbVar.d) {
            pe4.H(this.a).b(cqbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ds7.f(this.a).n(this, ds7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cqb cqbVar = (cqb) it.next();
                if (cqbVar.d && !cqbVar.e) {
                    pe4.H(this.a).b(cqbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eqb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(cqb cqbVar) {
        if (cqbVar.d) {
            return;
        }
        cqbVar.d = true;
        pe4.H(this.a).i0(cqbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
