package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class kpb implements zt9, jr7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public kpb(int i, boolean z) {
        this.a = i;
        this.b = z;
        nr7.f(i).a(this, nr7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        ipb ipbVar = (ipb) this.c.get(Long.valueOf(j));
        if (!this.d && ipbVar != null && !ipbVar.e) {
            e(ipbVar);
            ipbVar.b = Math.max(ipbVar.b, j2 + j3);
            vd4.H(this.a).o(file.getAbsolutePath(), this.b, ipbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        ipb ipbVar = (ipb) this.c.get(Long.valueOf(j));
        if (!this.d && ipbVar != null && !ipbVar.e) {
            e(ipbVar);
            ipbVar.b = Math.max(ipbVar.b, j2);
            ipbVar.c = j2;
            vd4.H(this.a).o(file.getAbsolutePath(), this.b, ipbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        ipb ipbVar = (ipb) this.c.remove(Long.valueOf(j));
        if (ipbVar == null) {
            return;
        }
        ipbVar.e = true;
        if (ipbVar.d) {
            vd4.H(this.a).b(ipbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        nr7.f(this.a).n(this, nr7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                ipb ipbVar = (ipb) it.next();
                if (ipbVar.d && !ipbVar.e) {
                    vd4.H(this.a).b(ipbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kpb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(ipb ipbVar) {
        if (ipbVar.d) {
            return;
        }
        ipbVar.d = true;
        vd4.H(this.a).i0(ipbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
