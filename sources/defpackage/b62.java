package defpackage;

import android.location.Location;
public final class b62 implements pv2 {
    public final byte a;
    public final h62 b;

    public b62(h62 h62Var, byte b) {
        this.a = b;
        this.b = h62Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                h62Var.h0((w45) obj);
                return;
            default:
                h62Var.o0((Location) obj);
                return;
        }
    }
}
