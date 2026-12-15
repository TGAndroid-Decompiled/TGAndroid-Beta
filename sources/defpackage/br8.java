package defpackage;

import android.view.View;
public final class br8 implements View.OnClickListener {
    public final byte a;
    public final v06 b;

    public br8(v06 v06Var, byte b) {
        this.a = b;
        this.b = v06Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                e41.e();
                v06Var.s();
                return;
            default:
                e41.e();
                v06Var.s();
                return;
        }
    }
}
