package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
public final class tc2 extends ClickableSpan {
    public final k2d a;
    public final uc2 b;

    public tc2(uc2 uc2Var, k2d k2dVar) {
        this.b = uc2Var;
        this.a = k2dVar;
    }

    @Override
    public final void onClick(View view) {
        pd2 pd2Var = this.b.a;
        id2 id2Var = pd2Var.Eb;
        if (id2Var != null) {
            id2Var.W1(pd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
