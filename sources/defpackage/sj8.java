package defpackage;

import android.net.Uri;
public final class sj8 implements zmc {
    public final byte a;
    public final xj8 b;
    public final boolean c;

    public sj8(xj8 xj8Var, boolean z, byte b) {
        this.a = b;
        this.b = xj8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        xj8 xj8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                m41.F(xj8Var.b.f0, z).j();
                return;
            default:
                m41.F(xj8Var.b.f0, z).j();
                return;
        }
    }
}
