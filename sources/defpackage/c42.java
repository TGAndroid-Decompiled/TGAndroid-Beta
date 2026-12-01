package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class c42 extends w7b {
    public final byte L = 1;
    public final Object M;

    public c42(t4c t4cVar, Context context, rm4 rm4Var) {
        super(context, rm4Var, 0, null);
        this.M = t4cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                t4c t4cVar = (t4c) this.M;
                w2c w2cVar = t4cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) w2cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) w2cVar.d).animate().cancel();
                TextView textView = (TextView) t4cVar.n.d;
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
                return super.getTranslationY() - ((p42) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                r8a r8aVar = ((n8a) this.M).d;
                super.onMeasure(i, vo8.f(r8aVar.e, r8aVar.n - r8aVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((p42) this.M).b0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public c42(int i, d73 d73Var, n8a n8aVar, Context context) {
        super(context, null, i, d73Var);
        this.M = n8aVar;
    }

    public c42(p42 p42Var, Context context, rm4 rm4Var, vsb vsbVar) {
        super(context, rm4Var, 1, vsbVar);
        this.M = p42Var;
    }
}
