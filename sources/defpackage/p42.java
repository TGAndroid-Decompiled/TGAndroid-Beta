package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class p42 extends gab {
    public final byte L = 1;
    public final Object M;

    public p42(f7c f7cVar, Context context, vn4 vn4Var) {
        super(context, vn4Var, 0, null);
        this.M = f7cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                f7c f7cVar = (f7c) this.M;
                i5c i5cVar = f7cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) i5cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) i5cVar.d).animate().cancel();
                TextView textView = (TextView) f7cVar.n.d;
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
                return super.getTranslationY() - ((c52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                raa raaVar = ((naa) this.M).d;
                super.onMeasure(i, xq8.f(raaVar.e, raaVar.n - raaVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((c52) this.M).b0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public p42(int i, w73 w73Var, naa naaVar, Context context) {
        super(context, null, i, w73Var);
        this.M = naaVar;
    }

    public p42(c52 c52Var, Context context, vn4 vn4Var, hvb hvbVar) {
        super(context, vn4Var, 1, hvbVar);
        this.M = c52Var;
    }
}
