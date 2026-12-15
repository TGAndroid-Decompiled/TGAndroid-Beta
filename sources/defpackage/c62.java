package defpackage;

import android.location.Location;
public final class c62 implements fw2 {
    public final byte a;
    public final i62 b;

    public c62(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                i62Var.i0((q65) obj);
                return;
            default:
                i62Var.p0((Location) obj);
                return;
        }
    }
}
