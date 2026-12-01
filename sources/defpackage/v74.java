package defpackage;

import android.media.MediaFormat;
public final class v74 implements wjc, zk8 {
    public wjc a;
    public v74 b;

    public final void a() {
        v74 v74Var = this.b;
        if (v74Var != null) {
            v74Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, kq4 kq4Var, MediaFormat mediaFormat) {
        wjc wjcVar = this.a;
        if (wjcVar != null) {
            wjcVar.b(j, j2, kq4Var, mediaFormat);
        }
    }

    public final void c() {
        v74 v74Var = this.b;
        if (v74Var != null) {
            v74Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                kic.d();
                return;
            }
            this.b = (v74) obj;
            return;
        }
        this.a = (wjc) obj;
    }
}
