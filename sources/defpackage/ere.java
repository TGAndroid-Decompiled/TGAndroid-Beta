package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class ere implements ss7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public ere(int i, boolean z) {
        this.a = i;
        this.b = z;
        ws7.f(i).a(this, ws7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        dre dreVar = (dre) this.c.get(Long.valueOf(j));
        if (!this.d && dreVar != null && !dreVar.e) {
            e(dreVar);
            dreVar.b = Math.max(dreVar.b, j2 + j3);
            le4.I(this.a).p(file.getAbsolutePath(), this.b, dreVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        dre dreVar = (dre) this.c.get(Long.valueOf(j));
        if (!this.d && dreVar != null && !dreVar.e) {
            e(dreVar);
            dreVar.b = Math.max(dreVar.b, j2);
            dreVar.c = j2;
            le4.I(this.a).p(file.getAbsolutePath(), this.b, dreVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        dre dreVar = (dre) this.c.remove(Long.valueOf(j));
        if (dreVar == null) {
            return;
        }
        dreVar.e = true;
        if (dreVar.d) {
            le4.I(this.a).b(dreVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ws7.f(this.a).n(this, ws7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                dre dreVar = (dre) it.next();
                if (dreVar.d && !dreVar.e) {
                    le4.I(this.a).b(dreVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ere.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(dre dreVar) {
        if (dreVar.d) {
            return;
        }
        dreVar.d = true;
        le4.I(this.a).j0(dreVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
