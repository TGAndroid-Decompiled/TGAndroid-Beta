package defpackage;

import android.net.Uri;
public final class cl8 implements ubf {
    public final byte a;
    public final hl8 b;
    public final boolean c;

    public cl8(hl8 hl8Var, boolean z, byte b) {
        this.a = b;
        this.b = hl8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        hl8 hl8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                v41.F(hl8Var.b.i0, z).j();
                return;
            default:
                v41.F(hl8Var.b.i0, z).j();
                return;
        }
    }
}
