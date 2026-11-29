package defpackage;

import android.net.Uri;
public final class kd8 implements rfc {
    public final byte a;
    public final pd8 b;
    public final boolean c;

    public kd8(pd8 pd8Var, boolean z, byte b) {
        this.a = b;
        this.b = pd8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        pd8 pd8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                d41.F(pd8Var.b.f0, z).j();
                return;
            default:
                d41.F(pd8Var.b.f0, z).j();
                return;
        }
    }
}
