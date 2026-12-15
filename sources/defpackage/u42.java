package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class u42 extends wcb {
    public final byte L = 1;
    public final Object M;

    public u42(z9c z9cVar, Context context, qo4 qo4Var) {
        super(context, qo4Var, 0, null);
        this.M = z9cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                z9c z9cVar = (z9c) this.M;
                d8c d8cVar = z9cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) d8cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) d8cVar.d).animate().cancel();
                TextView textView = (TextView) z9cVar.n.d;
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
                xca xcaVar = ((tca) this.M).d;
                super.onMeasure(i, ct8.f(xcaVar.e, xcaVar.n - xcaVar.r.getPaddingTop(), 1073741824));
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

    public u42(int i, s83 s83Var, tca tcaVar, Context context) {
        super(context, null, i, s83Var);
        this.M = tcaVar;
    }

    public u42(h52 h52Var, Context context, qo4 qo4Var, yxb yxbVar) {
        super(context, qo4Var, 1, yxbVar);
        this.M = h52Var;
    }
}
