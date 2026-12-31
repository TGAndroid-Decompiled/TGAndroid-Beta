package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
public final class lb2 extends ClickableSpan {
    public final s8d a;
    public final mb2 b;

    public lb2(mb2 mb2Var, s8d s8dVar) {
        this.b = mb2Var;
        this.a = s8dVar;
    }

    @Override
    public final void onClick(View view) {
        hc2 hc2Var = this.b.a;
        ac2 ac2Var = hc2Var.Eb;
        if (ac2Var != null) {
            ac2Var.Q1(hc2Var, this.a, 0.0f, 0.0f);
        }
    }
}
