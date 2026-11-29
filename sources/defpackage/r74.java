package defpackage;

import android.media.MediaFormat;
public final class r74 implements uhc, wi8 {
    public uhc a;
    public r74 b;

    public final void a() {
        r74 r74Var = this.b;
        if (r74Var != null) {
            r74Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        uhc uhcVar = this.a;
        if (uhcVar != null) {
            uhcVar.b(j, j2, np4Var, mediaFormat);
        }
    }

    public final void c() {
        r74 r74Var = this.b;
        if (r74Var != null) {
            r74Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                xjc.d();
                return;
            }
            this.b = (r74) obj;
            return;
        }
        this.a = (uhc) obj;
    }
}
