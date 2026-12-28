package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class rd3 {
    public final Context a;
    public final gt2 b;
    public final aye c;
    public final chi d;
    public final ug3 e;
    public final od3 f;
    public final oh9 g;
    public final ph8 h;
    public final un2 i;
    public final cpb j;
    public final LogSessionId k;
    public final boolean l;
    public final bf3 m;
    public final String n;
    public final cb4 o = new cb4();
    public final yu9 p = new yu9(this, (byte) 29);
    public iye q;

    public rd3(Context context, gt2 gt2Var, aye ayeVar, chi chiVar, ug3 ug3Var, od3 od3Var, oh9 oh9Var, ph8 ph8Var, un2 un2Var, cpb cpbVar, LogSessionId logSessionId, boolean z, bf3 bf3Var, String str) {
        this.a = context;
        this.b = gt2Var;
        this.c = ayeVar;
        this.d = chiVar;
        this.e = ug3Var;
        this.f = od3Var;
        this.g = oh9Var;
        this.h = ph8Var;
        this.i = un2Var;
        this.j = cpbVar;
        this.k = logSessionId;
        this.m = bf3Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        iye iyeVar = this.q;
        if (iyeVar != null) {
            synchronized (iyeVar.s) {
                if (!iyeVar.B) {
                    iyeVar.e();
                    iyeVar.i.d(null, 4, 1, 0).b();
                    iyeVar.o.b();
                    iyeVar.o.d();
                    RuntimeException runtimeException = iyeVar.y;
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
        iye iyeVar = this.q;
        if (iyeVar == null) {
            return 0;
        }
        synchronized (iyeVar.q) {
            i = iyeVar.z;
            if (i == 2) {
                i50Var.a = iyeVar.A;
            }
        }
        return i;
    }
}
