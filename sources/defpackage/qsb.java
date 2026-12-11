package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class qsb implements tw9, nu7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public qsb(int i, boolean z) {
        this.a = i;
        this.b = z;
        ru7.f(i).a(this, ru7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        osb osbVar = (osb) this.c.get(Long.valueOf(j));
        if (!this.d && osbVar != null && !osbVar.e) {
            e(osbVar);
            osbVar.b = Math.max(osbVar.b, j2 + j3);
            gf4.H(this.a).o(file.getAbsolutePath(), this.b, osbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        osb osbVar = (osb) this.c.get(Long.valueOf(j));
        if (!this.d && osbVar != null && !osbVar.e) {
            e(osbVar);
            osbVar.b = Math.max(osbVar.b, j2);
            osbVar.c = j2;
            gf4.H(this.a).o(file.getAbsolutePath(), this.b, osbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        osb osbVar = (osb) this.c.remove(Long.valueOf(j));
        if (osbVar == null) {
            return;
        }
        osbVar.e = true;
        if (osbVar.d) {
            gf4.H(this.a).b(osbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ru7.f(this.a).n(this, ru7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                osb osbVar = (osb) it.next();
                if (osbVar.d && !osbVar.e) {
                    gf4.H(this.a).b(osbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(osb osbVar) {
        if (osbVar.d) {
            return;
        }
        osbVar.d = true;
        gf4.H(this.a).i0(osbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
