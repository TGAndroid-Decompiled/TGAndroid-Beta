package defpackage;

import android.net.Uri;
public final class jf8 implements phc {
    public final byte a;
    public final of8 b;
    public final boolean c;

    public jf8(of8 of8Var, boolean z, byte b) {
        this.a = b;
        this.b = of8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        of8 of8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                p31.F(of8Var.b.f0, z).j();
                return;
            default:
                p31.F(of8Var.b.f0, z).j();
                return;
        }
    }
}
