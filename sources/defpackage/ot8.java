package defpackage;

import android.content.Context;
public final class ot8 implements v19 {
    public final byte a = 1;
    public final v19 b;
    public final v9 c;

    public ot8(v9 v9Var, v19 v19Var) {
        this.c = v9Var;
        this.b = v19Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        v9 v9Var = this.c;
        v19 v19Var = this.b;
        switch (b) {
            case 0:
                return new nt8((Context) v9Var.a, (ekf) v19Var.mo4get());
            default:
                return new pe9((ft) v19Var.mo4get(), (ux2) v9Var.a);
        }
    }

    public ot8(v19 v19Var, v9 v9Var) {
        this.b = v19Var;
        this.c = v9Var;
    }
}
