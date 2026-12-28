package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
public final class sc2 extends ClickableSpan {
    public final qzc a;
    public final tc2 b;

    public sc2(tc2 tc2Var, qzc qzcVar) {
        this.b = tc2Var;
        this.a = qzcVar;
    }

    @Override
    public final void onClick(View view) {
        od2 od2Var = this.b.a;
        hd2 hd2Var = od2Var.rb;
        if (hd2Var != null) {
            hd2Var.W1(od2Var, this.a, 0.0f, 0.0f);
        }
    }
}
