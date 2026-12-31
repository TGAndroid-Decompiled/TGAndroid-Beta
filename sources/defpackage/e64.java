package defpackage;

import android.content.Context;
public final class e64 implements v19 {
    public final byte a;
    public final v9 b;

    public e64(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new d64((x19) v9Var.a);
            default:
                return new le6((Context) v9Var.a);
        }
    }
}
