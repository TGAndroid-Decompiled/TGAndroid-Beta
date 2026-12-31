package defpackage;

import android.view.View;
public final class js0 implements View.OnClickListener {
    public final byte a;
    public final qs0 b;

    public js0(qs0 qs0Var, byte b) {
        this.a = b;
        this.b = qs0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        qs0 qs0Var = this.b;
        switch (b) {
            case 0:
                rja rjaVar = qs0Var.J;
                f8b f8bVar = qs0Var.a;
                if (f8bVar == null) {
                    str = "";
                } else {
                    str = f8bVar.E;
                }
                rjaVar.a(str);
                return;
            default:
                qs0Var.J.b(qs0Var.a.E);
                return;
        }
    }
}
