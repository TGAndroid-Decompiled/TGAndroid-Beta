package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class i42 extends v5b {
    public final byte L = 1;
    public final Object M;

    public i42(u2c u2cVar, Context context, xl4 xl4Var) {
        super(context, xl4Var, 0, null);
        this.M = u2cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                u2c u2cVar = (u2c) this.M;
                w0c w0cVar = u2cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) w0cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) w0cVar.d).animate().cancel();
                TextView textView = (TextView) u2cVar.n.d;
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
                return super.getTranslationY() - ((v42) this.M).N;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                r6a r6aVar = ((n6a) this.M).d;
                super.onMeasure(i, um8.f(r6aVar.e, r6aVar.n - r6aVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((v42) this.M).N);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public i42(int i, f73 f73Var, n6a n6aVar, Context context) {
        super(context, null, i, f73Var);
        this.M = n6aVar;
    }

    public i42(v42 v42Var, Context context, xl4 xl4Var, wqb wqbVar) {
        super(context, xl4Var, 1, wqbVar);
        this.M = v42Var;
    }
}
