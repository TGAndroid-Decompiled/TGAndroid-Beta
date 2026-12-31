package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class dc3 {
    public final Context a;
    public final rr2 b;
    public final n9f c;
    public final hsi d;
    public final ef3 e;
    public final ac3 f;
    public final wd9 g;
    public final w6b h;
    public final hm2 i;
    public final zjb j;
    public final LogSessionId k;
    public final boolean l;
    public final dig m;
    public final String n;
    public final c94 o = new c94();
    public final dig p = new dig(this);
    public v9f q;

    public dc3(Context context, rr2 rr2Var, n9f n9fVar, hsi hsiVar, ef3 ef3Var, ac3 ac3Var, wd9 wd9Var, w6b w6bVar, hm2 hm2Var, zjb zjbVar, LogSessionId logSessionId, boolean z, dig digVar, String str) {
        this.a = context;
        this.b = rr2Var;
        this.c = n9fVar;
        this.d = hsiVar;
        this.e = ef3Var;
        this.f = ac3Var;
        this.g = wd9Var;
        this.h = w6bVar;
        this.i = hm2Var;
        this.j = zjbVar;
        this.k = logSessionId;
        this.m = digVar;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        v9f v9fVar = this.q;
        if (v9fVar != null) {
            synchronized (v9fVar.s) {
                if (!v9fVar.B) {
                    v9fVar.e();
                    v9fVar.i.d(null, 4, 1, 0).b();
                    v9fVar.o.b();
                    v9fVar.o.d();
                    RuntimeException runtimeException = v9fVar.y;
                    if (runtimeException == null) {
                        return;
                    }
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(d50 d50Var) {
        int i;
        v9f v9fVar = this.q;
        if (v9fVar == null) {
            return 0;
        }
        synchronized (v9fVar.q) {
            i = v9fVar.z;
            if (i == 2) {
                d50Var.a = v9fVar.A;
            }
        }
        return i;
    }
}
