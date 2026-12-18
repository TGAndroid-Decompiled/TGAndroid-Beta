package defpackage;

import android.location.Location;
public final class e72 implements lx2 {
    public final byte a;
    public final k72 b;

    public e72(k72 k72Var, byte b) {
        this.a = b;
        this.b = k72Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                k72Var.h0((jb5) obj);
                return;
            default:
                k72Var.o0((Location) obj);
                return;
        }
    }
}
