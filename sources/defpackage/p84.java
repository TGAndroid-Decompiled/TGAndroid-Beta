package defpackage;

import android.media.MediaFormat;
public final class p84 implements ukc, rl8 {
    public ukc a;
    public p84 b;

    public final void a() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, dr4 dr4Var, MediaFormat mediaFormat) {
        ukc ukcVar = this.a;
        if (ukcVar != null) {
            ukcVar.b(j, j2, dr4Var, mediaFormat);
        }
    }

    public final void c() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.c();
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
            this.b = (p84) obj;
            return;
        }
        this.a = (ukc) obj;
    }
}
