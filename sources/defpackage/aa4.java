package defpackage;

import android.media.MediaFormat;
public final class aa4 implements gef, pq8 {
    public gef a;
    public aa4 b;

    @Override
    public final void a(long j, long j2, et4 et4Var, MediaFormat mediaFormat) {
        gef gefVar = this.a;
        if (gefVar != null) {
            gefVar.a(j, j2, et4Var, mediaFormat);
        }
    }

    public final void b() {
        aa4 aa4Var = this.b;
        if (aa4Var != null) {
            aa4Var.b();
        }
    }

    public final void c() {
        aa4 aa4Var = this.b;
        if (aa4Var != null) {
            aa4Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                cze.e();
                return;
            }
            this.b = (aa4) obj;
            return;
        }
        this.a = (gef) obj;
    }
}
