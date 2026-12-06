package defpackage;

import android.media.MediaFormat;
public final class t84 implements pmc, fn8 {
    public pmc a;
    public t84 b;

    public final void a() {
        t84 t84Var = this.b;
        if (t84Var != null) {
            t84Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, or4 or4Var, MediaFormat mediaFormat) {
        pmc pmcVar = this.a;
        if (pmcVar != null) {
            pmcVar.b(j, j2, or4Var, mediaFormat);
        }
    }

    public final void c() {
        t84 t84Var = this.b;
        if (t84Var != null) {
            t84Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                lec.d();
                return;
            }
            this.b = (t84) obj;
            return;
        }
        this.a = (pmc) obj;
    }
}
