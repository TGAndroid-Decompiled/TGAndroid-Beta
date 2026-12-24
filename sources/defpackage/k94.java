package defpackage;

import android.media.MediaFormat;
public final class k94 implements ksc, yq8 {
    public ksc a;
    public k94 b;

    public final void a() {
        k94 k94Var = this.b;
        if (k94Var != null) {
            k94Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        ksc kscVar = this.a;
        if (kscVar != null) {
            kscVar.b(j, j2, is4Var, mediaFormat);
        }
    }

    public final void c() {
        k94 k94Var = this.b;
        if (k94Var != null) {
            k94Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                xhc.e();
                return;
            }
            this.b = (k94) obj;
            return;
        }
        this.a = (ksc) obj;
    }
}
