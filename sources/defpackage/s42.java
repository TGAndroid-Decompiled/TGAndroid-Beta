package defpackage;

import android.location.Location;
public final class s42 implements yt2 {
    public final byte a;
    public final x42 b;

    public s42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.S((p25) obj);
                return;
            default:
                x42Var.a0((Location) obj);
                return;
        }
    }
}
