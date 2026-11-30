package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class m32 extends u6b {
    public final byte L = 1;
    public final Object M;

    public m32(r3c r3cVar, Context context, ul4 ul4Var) {
        super(context, ul4Var, 0, null);
        this.M = r3cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                r3c r3cVar = (r3c) this.M;
                s1c s1cVar = r3cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) s1cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) s1cVar.d).animate().cancel();
                TextView textView = (TextView) r3cVar.n.d;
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
                return super.getTranslationY() - ((z32) this.M).N;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                r7a r7aVar = ((n7a) this.M).d;
                super.onMeasure(i, tn8.f(r7aVar.e, r7aVar.n - r7aVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((z32) this.M).N);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public m32(int i, j63 j63Var, n7a n7aVar, Context context) {
        super(context, null, i, j63Var);
        this.M = n7aVar;
    }

    public m32(z32 z32Var, Context context, ul4 ul4Var, trb trbVar) {
        super(context, ul4Var, 1, trbVar);
        this.M = z32Var;
    }
}
