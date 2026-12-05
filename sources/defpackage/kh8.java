package defpackage;

import android.net.Uri;
public final class kh8 implements fkc {
    public final byte a;
    public final ph8 b;
    public final boolean c;

    public kh8(ph8 ph8Var, boolean z, byte b) {
        this.a = b;
        this.b = ph8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        ph8 ph8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                c41.F(ph8Var.b.f0, z).j();
                return;
            default:
                c41.F(ph8Var.b.f0, z).j();
                return;
        }
    }
}
