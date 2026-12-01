package defpackage;

import android.location.Location;
public final class j52 implements su2 {
    public final byte a;
    public final p52 b;

    public j52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                p52Var.h0((n35) obj);
                return;
            default:
                p52Var.o0((Location) obj);
                return;
        }
    }
}
