package defpackage;

import android.net.Uri;
public final class ad8 implements gfc {
    public final byte a;
    public final fd8 b;
    public final boolean c;

    public ad8(fd8 fd8Var, boolean z, byte b) {
        this.a = b;
        this.b = fd8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        fd8 fd8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                e31.F(fd8Var.b.f0, z).j();
                return;
            default:
                e31.F(fd8Var.b.f0, z).j();
                return;
        }
    }
}
