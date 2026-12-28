package defpackage;

import android.net.Uri;
public final class kj8 implements d8f {
    public final byte a;
    public final pj8 b;
    public final boolean c;

    public kj8(pj8 pj8Var, boolean z, byte b) {
        this.a = b;
        this.b = pj8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        pj8 pj8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                u41.F(pj8Var.b.i0, z).j();
                return;
            default:
                u41.F(pj8Var.b.i0, z).j();
                return;
        }
    }
}
