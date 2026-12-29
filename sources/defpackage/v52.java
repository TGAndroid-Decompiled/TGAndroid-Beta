package defpackage;

import android.location.Location;
public final class v52 implements pv2 {
    public final byte a;
    public final b62 b;

    public v52(b62 b62Var, byte b) {
        this.a = b;
        this.b = b62Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
                b62Var.i0((k85) obj);
                return;
            default:
                b62Var.p0((Location) obj);
                return;
        }
    }
}
