package defpackage;

import android.location.Location;
public final class b82 implements oy2 {
    public final byte a;
    public final h82 b;

    public b82(h82 h82Var, byte b) {
        this.a = b;
        this.b = h82Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        h82 h82Var = this.b;
        switch (b) {
            case 0:
                h82Var.h0((sc5) obj);
                return;
            default:
                h82Var.o0((Location) obj);
                return;
        }
    }
}
