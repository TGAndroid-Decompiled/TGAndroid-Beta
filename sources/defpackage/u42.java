package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class u42 extends tcb {
    public final byte L = 1;
    public final Object M;

    public u42(s9c s9cVar, Context context, oo4 oo4Var) {
        super(context, oo4Var, 0, null);
        this.M = s9cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                s9c s9cVar = (s9c) this.M;
                w7c w7cVar = s9cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) w7cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) w7cVar.d).animate().cancel();
                TextView textView = (TextView) s9cVar.n.d;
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
                uca ucaVar = ((qca) this.M).d;
                super.onMeasure(i, zs8.f(ucaVar.e, ucaVar.n - ucaVar.r.getPaddingTop(), 1073741824));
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

    public u42(int i, s83 s83Var, qca qcaVar, Context context) {
        super(context, null, i, s83Var);
        this.M = qcaVar;
    }

    public u42(h52 h52Var, Context context, oo4 oo4Var, rxb rxbVar) {
        super(context, oo4Var, 1, rxbVar);
        this.M = h52Var;
    }
}
