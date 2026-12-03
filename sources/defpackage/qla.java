package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class qla extends nz8 {
    public final toa W;

    public qla(toa toaVar, e eVar, Context context, int i, long j, rtb rtbVar, im0 im0Var) {
        super(eVar, context, i, j, rtbVar, im0Var);
        this.W = toaVar;
    }

    @Override
    public final void q(boolean z) {
        float f;
        float f2;
        toa toaVar = this.W;
        TextView textView = toaVar.t0;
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
        scaleX.scaleY(f3).withEndAction(new q88((byte) 13, this, z)).start();
        toaVar.G1(true);
        toaVar.Q0();
    }
}
