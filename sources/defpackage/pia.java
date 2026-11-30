package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class pia extends kw8 {
    public final sla W;

    public pia(sla slaVar, e eVar, Context context, int i, long j, kqb kqbVar, ll0 ll0Var) {
        super(eVar, context, i, j, kqbVar, ll0Var);
        this.W = slaVar;
    }

    @Override
    public final void q(boolean z) {
        float f;
        float f2;
        sla slaVar = this.W;
        TextView textView = slaVar.t0;
        textView.setVisibility(0);
        ViewPropertyAnimator animate = textView.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.4f;
        }
        scaleX.scaleY(f3).withEndAction(new q58((byte) 13, this, z)).start();
        slaVar.G1(true);
        slaVar.Q0();
    }
}
