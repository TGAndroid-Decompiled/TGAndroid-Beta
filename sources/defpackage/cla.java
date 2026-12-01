package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class cla extends xy8 {
    public final foa W;

    public cla(foa foaVar, e eVar, Context context, int i, long j, atb atbVar, wl0 wl0Var) {
        super(eVar, context, i, j, atbVar, wl0Var);
        this.W = foaVar;
    }

    @Override
    public final void q(boolean z) {
        float f;
        float f2;
        foa foaVar = this.W;
        TextView textView = foaVar.t0;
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
        scaleX.scaleY(f3).withEndAction(new b88((byte) 13, this, z)).start();
        foaVar.G1(true);
        foaVar.Q0();
    }
}
