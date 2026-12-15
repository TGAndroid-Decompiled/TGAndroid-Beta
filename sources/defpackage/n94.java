package defpackage;

import android.media.MediaFormat;
public final class n94 implements dpc, gp8 {
    public dpc a;
    public n94 b;

    public final void a() {
        n94 n94Var = this.b;
        if (n94Var != null) {
            n94Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        dpc dpcVar = this.a;
        if (dpcVar != null) {
            dpcVar.b(j, j2, is4Var, mediaFormat);
        }
    }

    public final void c() {
        n94 n94Var = this.b;
        if (n94Var != null) {
            n94Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                pfc.e();
                return;
            }
            this.b = (n94) obj;
            return;
        }
        this.a = (dpc) obj;
    }
}
