package defpackage;

import android.location.Location;
public final class r42 implements au2 {
    public final byte a;
    public final x42 b;

    public r42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.h0((p55) obj);
                return;
            default:
                x42Var.o0((Location) obj);
                return;
        }
    }
}
