package defpackage;

import android.media.MediaFormat;
public final class vd4 implements u0d, mx8 {
    public u0d a;
    public vd4 b;

    @Override
    public final void a(long j, long j2, ix4 ix4Var, MediaFormat mediaFormat) {
        u0d u0dVar = this.a;
        if (u0dVar != null) {
            u0dVar.a(j, j2, ix4Var, mediaFormat);
        }
    }

    public final void b() {
        vd4 vd4Var = this.b;
        if (vd4Var != null) {
            vd4Var.b();
        }
    }

    public final void c() {
        vd4 vd4Var = this.b;
        if (vd4Var != null) {
            vd4Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                w5c.o();
                return;
            }
            this.b = (vd4) obj;
            return;
        }
        this.a = (u0d) obj;
    }
}
