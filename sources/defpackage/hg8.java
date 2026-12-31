package defpackage;

import android.net.Uri;
public final class hg8 implements yjf {
    public final byte a;
    public final mg8 b;
    public final boolean c;

    public hg8(mg8 mg8Var, boolean z, byte b) {
        this.a = b;
        this.b = mg8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        mg8 mg8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                j41.F(mg8Var.b.i0, z).j();
                return;
            default:
                j41.F(mg8Var.b.i0, z).j();
                return;
        }
    }
}
