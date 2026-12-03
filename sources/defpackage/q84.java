package defpackage;

import android.media.MediaFormat;
public final class q84 implements ukc, rl8 {
    public ukc a;
    public q84 b;

    public final void a() {
        q84 q84Var = this.b;
        if (q84Var != null) {
            q84Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, er4 er4Var, MediaFormat mediaFormat) {
        ukc ukcVar = this.a;
        if (ukcVar != null) {
            ukcVar.b(j, j2, er4Var, mediaFormat);
        }
    }

    public final void c() {
        q84 q84Var = this.b;
        if (q84Var != null) {
            q84Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                rkc.c();
                return;
            }
            this.b = (q84) obj;
            return;
        }
        this.a = (ukc) obj;
    }
}
