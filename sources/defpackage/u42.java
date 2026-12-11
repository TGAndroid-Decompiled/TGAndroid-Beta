package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class u42 extends gbb {
    public final byte L = 1;
    public final Object M;

    public u42(z7c z7cVar, Context context, ao4 ao4Var) {
        super(context, ao4Var, 0, null);
        this.M = z7cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                z7c z7cVar = (z7c) this.M;
                d6c d6cVar = z7cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) d6cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) d6cVar.d).animate().cancel();
                TextView textView = (TextView) z7cVar.n.d;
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
                qba qbaVar = ((mba) this.M).d;
                super.onMeasure(i, zr8.f(qbaVar.e, qbaVar.n - qbaVar.r.getPaddingTop(), 1073741824));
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

    public u42(int i, e83 e83Var, mba mbaVar, Context context) {
        super(context, null, i, e83Var);
        this.M = mbaVar;
    }

    public u42(h52 h52Var, Context context, ao4 ao4Var, ewb ewbVar) {
        super(context, ao4Var, 1, ewbVar);
        this.M = h52Var;
    }
}
