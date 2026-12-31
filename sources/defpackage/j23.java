package defpackage;

import android.content.Context;
public final class j23 implements w19 {
    public final byte a;
    public final xt5 b;

    public j23(xt5 xt5Var, byte b) {
        this.a = b;
        this.b = xt5Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        xt5 xt5Var = this.b;
        switch (b) {
            case 0:
                return new oh2((Context) xt5Var.a, new Object(), new Object(), (byte) 5);
            default:
                return new iy9(iy9.d, (Context) xt5Var.a, "com.google.android.datatransport.events");
        }
    }
}
