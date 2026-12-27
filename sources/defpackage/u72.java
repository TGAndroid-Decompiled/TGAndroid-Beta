package defpackage;

import android.location.Location;
public final class u72 implements gy2 {
    public final byte a;
    public final a82 b;

    public u72(a82 a82Var, byte b) {
        this.a = b;
        this.b = a82Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        a82 a82Var = this.b;
        switch (b) {
            case 0:
                a82Var.i0((mc5) obj);
                return;
            default:
                a82Var.p0((Location) obj);
                return;
        }
    }
}
