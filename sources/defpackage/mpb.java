package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class mpb implements au9, kr7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public mpb(int i, boolean z) {
        this.a = i;
        this.b = z;
        or7.f(i).a(this, or7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        kpb kpbVar = (kpb) this.c.get(Long.valueOf(j));
        if (!this.d && kpbVar != null && !kpbVar.e) {
            e(kpbVar);
            kpbVar.b = Math.max(kpbVar.b, j2 + j3);
            ud4.H(this.a).o(file.getAbsolutePath(), this.b, kpbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        kpb kpbVar = (kpb) this.c.get(Long.valueOf(j));
        if (!this.d && kpbVar != null && !kpbVar.e) {
            e(kpbVar);
            kpbVar.b = Math.max(kpbVar.b, j2);
            kpbVar.c = j2;
            ud4.H(this.a).o(file.getAbsolutePath(), this.b, kpbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        kpb kpbVar = (kpb) this.c.remove(Long.valueOf(j));
        if (kpbVar == null) {
            return;
        }
        kpbVar.e = true;
        if (kpbVar.d) {
            ud4.H(this.a).b(kpbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        or7.f(this.a).n(this, or7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                kpb kpbVar = (kpb) it.next();
                if (kpbVar.d && !kpbVar.e) {
                    ud4.H(this.a).b(kpbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mpb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(kpb kpbVar) {
        if (kpbVar.d) {
            return;
        }
        kpbVar.d = true;
        ud4.H(this.a).i0(kpbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
