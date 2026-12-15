package defpackage;

import android.net.Uri;
public final class uj8 implements cnc {
    public final byte a;
    public final zj8 b;
    public final boolean c;

    public uj8(zj8 zj8Var, boolean z, byte b) {
        this.a = b;
        this.b = zj8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        zj8 zj8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                m41.F(zj8Var.b.f0, z).j();
                return;
            default:
                m41.F(zj8Var.b.f0, z).j();
                return;
        }
    }
}
