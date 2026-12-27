package defpackage;

import android.media.MediaFormat;
public final class od4 implements zje, hx8 {
    public zje a;
    public od4 b;

    @Override
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
        zje zjeVar = this.a;
        if (zjeVar != null) {
            zjeVar.a(j, j2, cx4Var, mediaFormat);
        }
    }

    public final void b() {
        od4 od4Var = this.b;
        if (od4Var != null) {
            od4Var.b();
        }
    }

    public final void c() {
        od4 od4Var = this.b;
        if (od4Var != null) {
            od4Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                zwd.f();
                return;
            }
            this.b = (od4) obj;
            return;
        }
        this.a = (zje) obj;
    }
}
