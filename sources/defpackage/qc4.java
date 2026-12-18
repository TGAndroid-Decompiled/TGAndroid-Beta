package defpackage;

import android.media.MediaFormat;
public final class qc4 implements jyc, zv8 {
    public jyc a;
    public qc4 b;

    @Override
    public final void a(long j, long j2, ew4 ew4Var, MediaFormat mediaFormat) {
        jyc jycVar = this.a;
        if (jycVar != null) {
            jycVar.a(j, j2, ew4Var, mediaFormat);
        }
    }

    public final void b() {
        qc4 qc4Var = this.b;
        if (qc4Var != null) {
            qc4Var.b();
        }
    }

    public final void c() {
        qc4 qc4Var = this.b;
        if (qc4Var != null) {
            qc4Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                nhc.g();
                return;
            }
            this.b = (qc4) obj;
            return;
        }
        this.a = (jyc) obj;
    }
}
