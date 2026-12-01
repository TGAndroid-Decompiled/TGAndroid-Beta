package defpackage;

import android.net.Uri;
public final class mf8 implements shc {
    public final byte a;
    public final rf8 b;
    public final boolean c;

    public mf8(rf8 rf8Var, boolean z, byte b) {
        this.a = b;
        this.b = rf8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        rf8 rf8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                p31.F(rf8Var.b.f0, z).j();
                return;
            default:
                p31.F(rf8Var.b.f0, z).j();
                return;
        }
    }
}
