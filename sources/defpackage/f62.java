package defpackage;

import android.location.Location;
public final class f62 implements vv2 {
    public final byte a;
    public final l62 b;

    public f62(l62 l62Var, byte b) {
        this.a = b;
        this.b = l62Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
                l62Var.h0((a65) obj);
                return;
            default:
                l62Var.o0((Location) obj);
                return;
        }
    }
}
