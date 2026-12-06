package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class u42 extends pab {
    public final byte L = 1;
    public final Object M;

    public u42(l7c l7cVar, Context context, wn4 wn4Var) {
        super(context, wn4Var, 0, null);
        this.M = l7cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                l7c l7cVar = (l7c) this.M;
                p5c p5cVar = l7cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) p5cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) p5cVar.d).animate().cancel();
                TextView textView = (TextView) l7cVar.n.d;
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
                cba cbaVar = ((yaa) this.M).d;
                super.onMeasure(i, er8.f(cbaVar.e, cbaVar.n - cbaVar.r.getPaddingTop(), 1073741824));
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

    public u42(int i, b83 b83Var, yaa yaaVar, Context context) {
        super(context, null, i, b83Var);
        this.M = yaaVar;
    }

    public u42(h52 h52Var, Context context, wn4 wn4Var, nvb nvbVar) {
        super(context, wn4Var, 1, nvbVar);
        this.M = h52Var;
    }
}
