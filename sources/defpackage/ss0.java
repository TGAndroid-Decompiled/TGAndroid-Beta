package defpackage;

import android.view.View;
public final class ss0 implements View.OnClickListener {
    public final byte a;
    public final bt0 b;

    public ss0(bt0 bt0Var, byte b) {
        this.a = b;
        this.b = bt0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        bt0 bt0Var = this.b;
        switch (b) {
            case 0:
                koa koaVar = bt0Var.J;
                qdb qdbVar = bt0Var.a;
                if (qdbVar == null) {
                    str = "";
                } else {
                    str = qdbVar.E;
                }
                koaVar.a(str);
                return;
            default:
                bt0Var.J.b(bt0Var.a.E);
                return;
        }
    }
}
