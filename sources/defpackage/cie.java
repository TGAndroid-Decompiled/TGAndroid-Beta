package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class cie implements ax7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public cie(int i, boolean z) {
        this.a = i;
        this.b = z;
        ex7.f(i).a(this, ex7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        bie bieVar = (bie) this.c.get(Long.valueOf(j));
        if (!this.d && bieVar != null && !bieVar.e) {
            e(bieVar);
            bieVar.b = Math.max(bieVar.b, j2 + j3);
            pg4.I(this.a).p(file.getAbsolutePath(), this.b, bieVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        bie bieVar = (bie) this.c.get(Long.valueOf(j));
        if (!this.d && bieVar != null && !bieVar.e) {
            e(bieVar);
            bieVar.b = Math.max(bieVar.b, j2);
            bieVar.c = j2;
            pg4.I(this.a).p(file.getAbsolutePath(), this.b, bieVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        bie bieVar = (bie) this.c.remove(Long.valueOf(j));
        if (bieVar == null) {
            return;
        }
        bieVar.e = true;
        if (bieVar.d) {
            pg4.I(this.a).b(bieVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ex7.f(this.a).n(this, ex7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                bie bieVar = (bie) it.next();
                if (bieVar.d && !bieVar.e) {
                    pg4.I(this.a).b(bieVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cie.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(bie bieVar) {
        if (bieVar.d) {
            return;
        }
        bieVar.d = true;
        pg4.I(this.a).j0(bieVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
