package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class sd3 {
    public final Context a;
    public final ht2 b;
    public final d1f c;
    public final wki d;
    public final vg3 e;
    public final pd3 f;
    public final gj9 g;
    public final hj8 h;
    public final vn2 i;
    public final krb j;
    public final LogSessionId k;
    public final boolean l;
    public final cf3 m;
    public final String n;
    public final db4 o = new db4();
    public final sw9 p = new sw9(this, (byte) 29);
    public l1f q;

    public sd3(Context context, ht2 ht2Var, d1f d1fVar, wki wkiVar, vg3 vg3Var, pd3 pd3Var, gj9 gj9Var, hj8 hj8Var, vn2 vn2Var, krb krbVar, LogSessionId logSessionId, boolean z, cf3 cf3Var, String str) {
        this.a = context;
        this.b = ht2Var;
        this.c = d1fVar;
        this.d = wkiVar;
        this.e = vg3Var;
        this.f = pd3Var;
        this.g = gj9Var;
        this.h = hj8Var;
        this.i = vn2Var;
        this.j = krbVar;
        this.k = logSessionId;
        this.m = cf3Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        l1f l1fVar = this.q;
        if (l1fVar != null) {
            synchronized (l1fVar.s) {
                if (!l1fVar.B) {
                    l1fVar.e();
                    l1fVar.i.d(null, 4, 1, 0).b();
                    l1fVar.o.b();
                    l1fVar.o.d();
                    RuntimeException runtimeException = l1fVar.y;
                    if (runtimeException == null) {
                        return;
                    }
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(i50 i50Var) {
        int i;
        l1f l1fVar = this.q;
        if (l1fVar == null) {
            return 0;
        }
        synchronized (l1fVar.q) {
            i = l1fVar.z;
            if (i == 2) {
                i50Var.a = l1fVar.A;
            }
        }
        return i;
    }
}
