package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class eob implements xs9, hq7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public eob(int i, boolean z) {
        this.a = i;
        this.b = z;
        lq7.f(i).a(this, lq7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        cob cobVar = (cob) this.c.get(Long.valueOf(j));
        if (!this.d && cobVar != null && !cobVar.e) {
            e(cobVar);
            cobVar.b = Math.max(cobVar.b, j2 + j3);
            zc4.H(this.a).o(file.getAbsolutePath(), this.b, cobVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        cob cobVar = (cob) this.c.get(Long.valueOf(j));
        if (!this.d && cobVar != null && !cobVar.e) {
            e(cobVar);
            cobVar.b = Math.max(cobVar.b, j2);
            cobVar.c = j2;
            zc4.H(this.a).o(file.getAbsolutePath(), this.b, cobVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        cob cobVar = (cob) this.c.remove(Long.valueOf(j));
        if (cobVar == null) {
            return;
        }
        cobVar.e = true;
        if (cobVar.d) {
            zc4.H(this.a).b(cobVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        lq7.f(this.a).n(this, lq7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cob cobVar = (cob) it.next();
                if (cobVar.d && !cobVar.e) {
                    zc4.H(this.a).b(cobVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eob.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(cob cobVar) {
        if (cobVar.d) {
            return;
        }
        cobVar.d = true;
        zc4.H(this.a).h0(cobVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
