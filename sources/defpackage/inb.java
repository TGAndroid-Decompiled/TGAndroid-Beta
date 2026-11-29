package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class inb implements yr9, kp7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public inb(int i, boolean z) {
        this.a = i;
        this.b = z;
        op7.f(i).a(this, op7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        gnb gnbVar = (gnb) this.c.get(Long.valueOf(j));
        if (!this.d && gnbVar != null && !gnbVar.e) {
            e(gnbVar);
            gnbVar.b = Math.max(gnbVar.b, j2 + j3);
            ad4.G(this.a).n(file.getAbsolutePath(), this.b, gnbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        gnb gnbVar = (gnb) this.c.get(Long.valueOf(j));
        if (!this.d && gnbVar != null && !gnbVar.e) {
            e(gnbVar);
            gnbVar.b = Math.max(gnbVar.b, j2);
            gnbVar.c = j2;
            ad4.G(this.a).n(file.getAbsolutePath(), this.b, gnbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        gnb gnbVar = (gnb) this.c.remove(Long.valueOf(j));
        if (gnbVar == null) {
            return;
        }
        gnbVar.e = true;
        if (gnbVar.d) {
            ad4.G(this.a).b(gnbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        op7.f(this.a).n(this, op7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                gnb gnbVar = (gnb) it.next();
                if (gnbVar.d && !gnbVar.e) {
                    ad4.G(this.a).b(gnbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.inb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(gnb gnbVar) {
        if (gnbVar.d) {
            return;
        }
        gnbVar.d = true;
        ad4.G(this.a).g0(gnbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
