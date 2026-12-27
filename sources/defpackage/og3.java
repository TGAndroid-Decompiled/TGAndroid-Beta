package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class og3 {
    public final Context a;
    public final vv2 b;
    public final y6e c;
    public final ihh d;
    public final pj3 e;
    public final lg3 f;
    public final tq9 g;
    public final qs8 h;
    public final jq2 i;
    public final a1c j;
    public final LogSessionId k;
    public final boolean l;
    public final kb5 m;
    public final String n;
    public final re4 o = new re4();
    public final kb5 p = new kb5(this);
    public g7e q;

    public og3(Context context, vv2 vv2Var, y6e y6eVar, ihh ihhVar, pj3 pj3Var, lg3 lg3Var, tq9 tq9Var, qs8 qs8Var, jq2 jq2Var, a1c a1cVar, LogSessionId logSessionId, boolean z, kb5 kb5Var, String str) {
        this.a = context;
        this.b = vv2Var;
        this.c = y6eVar;
        this.d = ihhVar;
        this.e = pj3Var;
        this.f = lg3Var;
        this.g = tq9Var;
        this.h = qs8Var;
        this.i = jq2Var;
        this.j = a1cVar;
        this.k = logSessionId;
        this.m = kb5Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        g7e g7eVar = this.q;
        if (g7eVar != null) {
            synchronized (g7eVar.s) {
                if (!g7eVar.B) {
                    g7eVar.e();
                    g7eVar.i.d(null, 4, 1, 0).b();
                    g7eVar.o.b();
                    g7eVar.o.d();
                    RuntimeException runtimeException = g7eVar.y;
                    if (runtimeException == null) {
                        return;
                    }
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(x50 x50Var) {
        int i;
        g7e g7eVar = this.q;
        if (g7eVar == null) {
            return 0;
        }
        synchronized (g7eVar.q) {
            i = g7eVar.z;
            if (i == 2) {
                x50Var.a = g7eVar.A;
            }
        }
        return i;
    }
}
