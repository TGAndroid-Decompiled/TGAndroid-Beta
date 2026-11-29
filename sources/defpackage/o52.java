package defpackage;

import android.location.Location;
public final class o52 implements uu2 {
    public final byte a;
    public final t52 b;

    public o52(t52 t52Var, byte b) {
        this.a = b;
        this.b = t52Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        t52 t52Var = this.b;
        switch (b) {
            case 0:
                t52Var.S((p25) obj);
                return;
            default:
                t52Var.a0((Location) obj);
                return;
        }
    }
}
