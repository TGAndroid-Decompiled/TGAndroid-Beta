package defpackage;

import android.media.MediaFormat;
public final class u74 implements tjc, xk8 {
    public tjc a;
    public u74 b;

    public final void a() {
        u74 u74Var = this.b;
        if (u74Var != null) {
            u74Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, jq4 jq4Var, MediaFormat mediaFormat) {
        tjc tjcVar = this.a;
        if (tjcVar != null) {
            tjcVar.b(j, j2, jq4Var, mediaFormat);
        }
    }

    public final void c() {
        u74 u74Var = this.b;
        if (u74Var != null) {
            u74Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                hic.d();
                return;
            }
            this.b = (u74) obj;
            return;
        }
        this.a = (tjc) obj;
    }
}
