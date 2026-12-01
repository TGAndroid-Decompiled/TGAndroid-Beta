package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class hpb implements wt9, gr7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public hpb(int i, boolean z) {
        this.a = i;
        this.b = z;
        kr7.f(i).a(this, kr7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        fpb fpbVar = (fpb) this.c.get(Long.valueOf(j));
        if (!this.d && fpbVar != null && !fpbVar.e) {
            e(fpbVar);
            fpbVar.b = Math.max(fpbVar.b, j2 + j3);
            ud4.H(this.a).o(file.getAbsolutePath(), this.b, fpbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        fpb fpbVar = (fpb) this.c.get(Long.valueOf(j));
        if (!this.d && fpbVar != null && !fpbVar.e) {
            e(fpbVar);
            fpbVar.b = Math.max(fpbVar.b, j2);
            fpbVar.c = j2;
            ud4.H(this.a).o(file.getAbsolutePath(), this.b, fpbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        fpb fpbVar = (fpb) this.c.remove(Long.valueOf(j));
        if (fpbVar == null) {
            return;
        }
        fpbVar.e = true;
        if (fpbVar.d) {
            ud4.H(this.a).b(fpbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        kr7.f(this.a).n(this, kr7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                fpb fpbVar = (fpb) it.next();
                if (fpbVar.d && !fpbVar.e) {
                    ud4.H(this.a).b(fpbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hpb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(fpb fpbVar) {
        if (fpbVar.d) {
            return;
        }
        fpbVar.d = true;
        ud4.H(this.a).i0(fpbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
