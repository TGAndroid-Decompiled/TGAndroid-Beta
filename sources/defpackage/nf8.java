package defpackage;

import android.net.Uri;
public final class nf8 implements vhc {
    public final byte a;
    public final sf8 b;
    public final boolean c;

    public nf8(sf8 sf8Var, boolean z, byte b) {
        this.a = b;
        this.b = sf8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        sf8 sf8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                p31.F(sf8Var.b.f0, z).j();
                return;
            default:
                p31.F(sf8Var.b.f0, z).j();
                return;
        }
    }
}
