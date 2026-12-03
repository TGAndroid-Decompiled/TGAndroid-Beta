package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class p42 extends s8b {
    public final byte L = 1;
    public final Object M;

    public p42(q5c q5cVar, Context context, kn4 kn4Var) {
        super(context, kn4Var, 0, null);
        this.M = q5cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                q5c q5cVar = (q5c) this.M;
                t3c t3cVar = q5cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) t3cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) t3cVar.d).animate().cancel();
                TextView textView = (TextView) q5cVar.n.d;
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
                j9a j9aVar = ((f9a) this.M).d;
                super.onMeasure(i, np8.f(j9aVar.e, j9aVar.n - j9aVar.r.getPaddingTop(), 1073741824));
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

    public p42(int i, w73 w73Var, f9a f9aVar, Context context) {
        super(context, null, i, w73Var);
        this.M = f9aVar;
    }

    public p42(c52 c52Var, Context context, kn4 kn4Var, rtb rtbVar) {
        super(context, kn4Var, 1, rtbVar);
        this.M = c52Var;
    }
}
