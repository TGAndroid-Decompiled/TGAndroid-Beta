package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class o2c implements o5a, r18 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public o2c(int i, boolean z) {
        this.a = i;
        this.b = z;
        v18.f(i).a(this, v18.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        m2c m2cVar = (m2c) this.c.get(Long.valueOf(j));
        if (!this.d && m2cVar != null && !m2cVar.e) {
            e(m2cVar);
            m2cVar.b = Math.max(m2cVar.b, j2 + j3);
            kj4.H(this.a).o(file.getAbsolutePath(), this.b, m2cVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        m2c m2cVar = (m2c) this.c.get(Long.valueOf(j));
        if (!this.d && m2cVar != null && !m2cVar.e) {
            e(m2cVar);
            m2cVar.b = Math.max(m2cVar.b, j2);
            m2cVar.c = j2;
            kj4.H(this.a).o(file.getAbsolutePath(), this.b, m2cVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        m2c m2cVar = (m2c) this.c.remove(Long.valueOf(j));
        if (m2cVar == null) {
            return;
        }
        m2cVar.e = true;
        if (m2cVar.d) {
            kj4.H(this.a).b(m2cVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        v18.f(this.a).n(this, v18.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                m2c m2cVar = (m2c) it.next();
                if (m2cVar.d && !m2cVar.e) {
                    kj4.H(this.a).b(m2cVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2c.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(m2c m2cVar) {
        if (m2cVar.d) {
            return;
        }
        m2cVar.d = true;
        kj4.H(this.a).i0(m2cVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
