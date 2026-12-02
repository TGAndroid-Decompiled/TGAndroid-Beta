package defpackage;

import android.net.Uri;
public final class dg8 implements qic {
    public final byte a;
    public final ig8 b;
    public final boolean c;

    public dg8(ig8 ig8Var, boolean z, byte b) {
        this.a = b;
        this.b = ig8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        ig8 ig8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                b41.F(ig8Var.b.f0, z).j();
                return;
            default:
                b41.F(ig8Var.b.f0, z).j();
                return;
        }
    }
}
