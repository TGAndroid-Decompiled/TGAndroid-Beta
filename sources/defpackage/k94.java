package defpackage;

import android.media.MediaFormat;
public final class k94 implements uoc, cp8 {
    public uoc a;
    public k94 b;

    public final void a() {
        k94 k94Var = this.b;
        if (k94Var != null) {
            k94Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, fs4 fs4Var, MediaFormat mediaFormat) {
        uoc uocVar = this.a;
        if (uocVar != null) {
            uocVar.b(j, j2, fs4Var, mediaFormat);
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
                gfc.e();
                return;
            }
            this.b = (k94) obj;
            return;
        }
        this.a = (uoc) obj;
    }
}
