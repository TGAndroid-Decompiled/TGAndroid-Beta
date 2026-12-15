package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class u42 extends xcb {
    public final byte L = 1;
    public final Object M;

    public u42(bac bacVar, Context context, ro4 ro4Var) {
        super(context, ro4Var, 0, null);
        this.M = bacVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                bac bacVar = (bac) this.M;
                f8c f8cVar = bacVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) f8cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) f8cVar.d).animate().cancel();
                TextView textView = (TextView) bacVar.n.d;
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
                yca ycaVar = ((uca) this.M).d;
                super.onMeasure(i, dt8.f(ycaVar.e, ycaVar.n - ycaVar.r.getPaddingTop(), 1073741824));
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

    public u42(int i, s83 s83Var, uca ucaVar, Context context) {
        super(context, null, i, s83Var);
        this.M = ucaVar;
    }

    public u42(h52 h52Var, Context context, ro4 ro4Var, ayb aybVar) {
        super(context, ro4Var, 1, aybVar);
        this.M = h52Var;
    }
}
