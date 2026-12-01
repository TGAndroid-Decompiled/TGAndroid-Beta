package defpackage;

import android.view.View;
public final class hr0 implements View.OnClickListener {
    public final byte a;
    public final rr0 b;

    public hr0(rr0 rr0Var, byte b) {
        this.a = b;
        this.b = rr0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                bla blaVar = rr0Var.a0;
                rab rabVar = rr0Var.a;
                if (rabVar == null) {
                    str = "";
                } else {
                    str = rabVar.E;
                }
                blaVar.a(str);
                return;
            default:
                rr0Var.a0.b(rr0Var.a.E);
                return;
        }
    }
}
