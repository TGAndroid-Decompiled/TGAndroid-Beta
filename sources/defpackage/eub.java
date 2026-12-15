package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class eub implements zx9, kv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public eub(int i, boolean z) {
        this.a = i;
        this.b = z;
        ov7.f(i).a(this, ov7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        cub cubVar = (cub) this.c.get(Long.valueOf(j));
        if (!this.d && cubVar != null && !cubVar.e) {
            e(cubVar);
            cubVar.b = Math.max(cubVar.b, j2 + j3);
            uf4.H(this.a).o(file.getAbsolutePath(), this.b, cubVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        cub cubVar = (cub) this.c.get(Long.valueOf(j));
        if (!this.d && cubVar != null && !cubVar.e) {
            e(cubVar);
            cubVar.b = Math.max(cubVar.b, j2);
            cubVar.c = j2;
            uf4.H(this.a).o(file.getAbsolutePath(), this.b, cubVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        cub cubVar = (cub) this.c.remove(Long.valueOf(j));
        if (cubVar == null) {
            return;
        }
        cubVar.e = true;
        if (cubVar.d) {
            uf4.H(this.a).b(cubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ov7.f(this.a).n(this, ov7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cub cubVar = (cub) it.next();
                if (cubVar.d && !cubVar.e) {
                    uf4.H(this.a).b(cubVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eub.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(cub cubVar) {
        if (cubVar.d) {
            return;
        }
        cubVar.d = true;
        uf4.H(this.a).i0(cubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
