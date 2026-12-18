package defpackage;

import android.net.Uri;
public final class kq8 implements yvc {
    public final byte a;
    public final pq8 b;
    public final boolean c;

    public kq8(pq8 pq8Var, boolean z, byte b) {
        this.a = b;
        this.b = pq8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        pq8 pq8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                d51.F(pq8Var.b.i0, z).j();
                return;
            default:
                d51.F(pq8Var.b.i0, z).j();
                return;
        }
    }
}
