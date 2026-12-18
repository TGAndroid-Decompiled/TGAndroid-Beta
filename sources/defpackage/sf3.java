package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class sf3 {
    public final Context a;
    public final av2 b;
    public final qlc c;
    public final pvf d;
    public final ui3 e;
    public final pf3 f;
    public final hp9 g;
    public final d99 h;
    public final pp2 i;
    public final fzb j;
    public final LogSessionId k;
    public final boolean l;
    public final ah3 m;
    public final String n;
    public final ud4 o = new ud4();
    public final y2a p = new y2a(this, (byte) 29);
    public ylc q;

    public sf3(Context context, av2 av2Var, qlc qlcVar, pvf pvfVar, ui3 ui3Var, pf3 pf3Var, hp9 hp9Var, d99 d99Var, pp2 pp2Var, fzb fzbVar, LogSessionId logSessionId, boolean z, ah3 ah3Var, String str) {
        this.a = context;
        this.b = av2Var;
        this.c = qlcVar;
        this.d = pvfVar;
        this.e = ui3Var;
        this.f = pf3Var;
        this.g = hp9Var;
        this.h = d99Var;
        this.i = pp2Var;
        this.j = fzbVar;
        this.k = logSessionId;
        this.m = ah3Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        ylc ylcVar = this.q;
        if (ylcVar != null) {
            synchronized (ylcVar.s) {
                if (!ylcVar.B) {
                    ylcVar.e();
                    ylcVar.i.d(null, 4, 1, 0).b();
                    ylcVar.o.b();
                    ylcVar.o.d();
                    RuntimeException runtimeException = ylcVar.y;
                    if (runtimeException == null) {
                        return;
                    }
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(z40 z40Var) {
        int i;
        ylc ylcVar = this.q;
        if (ylcVar == null) {
            return 0;
        }
        synchronized (ylcVar.q) {
            i = ylcVar.z;
            if (i == 2) {
                z40Var.a = ylcVar.A;
            }
        }
        return i;
    }
}
