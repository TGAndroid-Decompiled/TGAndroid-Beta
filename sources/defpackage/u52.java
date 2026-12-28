package defpackage;

import android.location.Location;
public final class u52 implements ov2 {
    public final byte a;
    public final a62 b;

    public u52(a62 a62Var, byte b) {
        this.a = b;
        this.b = a62Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        a62 a62Var = this.b;
        switch (b) {
            case 0:
                a62Var.i0((j85) obj);
                return;
            default:
                a62Var.p0((Location) obj);
                return;
        }
    }
}
