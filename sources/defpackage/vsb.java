package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class vsb implements cx9, zu7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public vsb(int i, boolean z) {
        this.a = i;
        this.b = z;
        dv7.f(i).a(this, dv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        tsb tsbVar = (tsb) this.c.get(Long.valueOf(j));
        if (!this.d && tsbVar != null && !tsbVar.e) {
            e(tsbVar);
            tsbVar.b = Math.max(tsbVar.b, j2 + j3);
            hf4.H(this.a).o(file.getAbsolutePath(), this.b, tsbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        tsb tsbVar = (tsb) this.c.get(Long.valueOf(j));
        if (!this.d && tsbVar != null && !tsbVar.e) {
            e(tsbVar);
            tsbVar.b = Math.max(tsbVar.b, j2);
            tsbVar.c = j2;
            hf4.H(this.a).o(file.getAbsolutePath(), this.b, tsbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        tsb tsbVar = (tsb) this.c.remove(Long.valueOf(j));
        if (tsbVar == null) {
            return;
        }
        tsbVar.e = true;
        if (tsbVar.d) {
            hf4.H(this.a).b(tsbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        dv7.f(this.a).n(this, dv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                tsb tsbVar = (tsb) it.next();
                if (tsbVar.d && !tsbVar.e) {
                    hf4.H(this.a).b(tsbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(tsb tsbVar) {
        if (tsbVar.d) {
            return;
        }
        tsbVar.d = true;
        hf4.H(this.a).i0(tsbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
