package defpackage;

import android.content.Context;
public final class l59 implements ie9 {
    public final byte a = 1;
    public final ie9 b;
    public final zo4 c;

    public l59(zo4 zo4Var, ie9 ie9Var) {
        this.c = zo4Var;
        this.b = ie9Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        zo4 zo4Var = this.c;
        ie9 ie9Var = this.b;
        switch (b) {
            case 0:
                return new k59((Context) zo4Var.b, (whe) ie9Var.mo11get());
            default:
                return new mr9((rt) ie9Var.mo11get(), (c23) zo4Var.b);
        }
    }

    public l59(ie9 ie9Var, zo4 zo4Var) {
        this.b = ie9Var;
        this.c = zo4Var;
    }
}
