package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class srb implements vv9, nt7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public srb(int i, boolean z) {
        this.a = i;
        this.b = z;
        rt7.f(i).a(this, rt7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        qrb qrbVar = (qrb) this.c.get(Long.valueOf(j));
        if (!this.d && qrbVar != null && !qrbVar.e) {
            e(qrbVar);
            qrbVar.b = Math.max(qrbVar.b, j2 + j3);
            ze4.H(this.a).o(file.getAbsolutePath(), this.b, qrbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        qrb qrbVar = (qrb) this.c.get(Long.valueOf(j));
        if (!this.d && qrbVar != null && !qrbVar.e) {
            e(qrbVar);
            qrbVar.b = Math.max(qrbVar.b, j2);
            qrbVar.c = j2;
            ze4.H(this.a).o(file.getAbsolutePath(), this.b, qrbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        qrb qrbVar = (qrb) this.c.remove(Long.valueOf(j));
        if (qrbVar == null) {
            return;
        }
        qrbVar.e = true;
        if (qrbVar.d) {
            ze4.H(this.a).b(qrbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        rt7.f(this.a).n(this, rt7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                qrb qrbVar = (qrb) it.next();
                if (qrbVar.d && !qrbVar.e) {
                    ze4.H(this.a).b(qrbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(qrb qrbVar) {
        if (qrbVar.d) {
            return;
        }
        qrbVar.d = true;
        ze4.H(this.a).i0(qrbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
