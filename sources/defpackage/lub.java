package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class lub implements cy9, nv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public lub(int i, boolean z) {
        this.a = i;
        this.b = z;
        rv7.f(i).a(this, rv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        jub jubVar = (jub) this.c.get(Long.valueOf(j));
        if (!this.d && jubVar != null && !jubVar.e) {
            e(jubVar);
            jubVar.b = Math.max(jubVar.b, j2 + j3);
            wf4.H(this.a).o(file.getAbsolutePath(), this.b, jubVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        jub jubVar = (jub) this.c.get(Long.valueOf(j));
        if (!this.d && jubVar != null && !jubVar.e) {
            e(jubVar);
            jubVar.b = Math.max(jubVar.b, j2);
            jubVar.c = j2;
            wf4.H(this.a).o(file.getAbsolutePath(), this.b, jubVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        jub jubVar = (jub) this.c.remove(Long.valueOf(j));
        if (jubVar == null) {
            return;
        }
        jubVar.e = true;
        if (jubVar.d) {
            wf4.H(this.a).b(jubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        rv7.f(this.a).n(this, rv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                jub jubVar = (jub) it.next();
                if (jubVar.d && !jubVar.e) {
                    wf4.H(this.a).b(jubVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lub.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(jub jubVar) {
        if (jubVar.d) {
            return;
        }
        jubVar.d = true;
        wf4.H(this.a).i0(jubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
