package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class u42 extends zcb {
    public final byte L = 1;
    public final Object M;

    public u42(dac dacVar, Context context, ro4 ro4Var) {
        super(context, ro4Var, 0, null);
        this.M = dacVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                dac dacVar = (dac) this.M;
                h8c h8cVar = dacVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) h8cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) h8cVar.d).animate().cancel();
                TextView textView = (TextView) dacVar.n.d;
                if (z) {
                    f = 0.0f;
                }
                textView.setAlpha(f);
                return;
            default:
                super.e(z, z2);
                return;
        }
    }

    @Override
    public final float getTranslationY() {
        switch (this.L) {
            case 0:
                return super.getTranslationY() - ((h52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                ada adaVar = ((wca) this.M).d;
                super.onMeasure(i, ft8.f(adaVar.e, adaVar.n - adaVar.r.getPaddingTop(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.L) {
            case 0:
                super.setTranslationY(f + ((h52) this.M).b0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public u42(int i, s83 s83Var, wca wcaVar, Context context) {
        super(context, null, i, s83Var);
        this.M = wcaVar;
    }

    public u42(h52 h52Var, Context context, ro4 ro4Var, cyb cybVar) {
        super(context, ro4Var, 1, cybVar);
        this.M = h52Var;
    }
}
