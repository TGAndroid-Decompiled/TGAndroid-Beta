package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class ug3 {
    public final Context a;
    public final bw2 b;
    public final mmc c;
    public final twf d;
    public final wj3 e;
    public final rg3 f;
    public final zp9 g;
    public final r29 h;
    public final pq2 i;
    public final a0c j;
    public final LogSessionId k;
    public final boolean l;
    public final ci3 m;
    public final String n;
    public final we4 o = new we4();
    public final m3a p = new m3a(this, (byte) 29);
    public umc q;

    public ug3(Context context, bw2 bw2Var, mmc mmcVar, twf twfVar, wj3 wj3Var, rg3 rg3Var, zp9 zp9Var, r29 r29Var, pq2 pq2Var, a0c a0cVar, LogSessionId logSessionId, boolean z, ci3 ci3Var, String str) {
        this.a = context;
        this.b = bw2Var;
        this.c = mmcVar;
        this.d = twfVar;
        this.e = wj3Var;
        this.f = rg3Var;
        this.g = zp9Var;
        this.h = r29Var;
        this.i = pq2Var;
        this.j = a0cVar;
        this.k = logSessionId;
        this.m = ci3Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        umc umcVar = this.q;
        if (umcVar != null) {
            synchronized (umcVar.s) {
                if (!umcVar.B) {
                    umcVar.e();
                    umcVar.i.d(null, 4, 1, 0).b();
                    umcVar.o.b();
                    umcVar.o.d();
                    RuntimeException runtimeException = umcVar.y;
                    if (runtimeException == null) {
                        return;
                    }
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(z50 z50Var) {
        int i;
        umc umcVar = this.q;
        if (umcVar == null) {
            return 0;
        }
        synchronized (umcVar.q) {
            i = umcVar.z;
            if (i == 2) {
                z50Var.a = umcVar.A;
            }
        }
        return i;
    }
}
