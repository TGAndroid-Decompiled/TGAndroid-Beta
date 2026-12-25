package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class r62 extends plb {
    public final byte O = 1;
    public final Object P;

    public r62(gjc gjcVar, Context context, nt4 nt4Var) {
        super(context, nt4Var, 0, null);
        this.P = gjcVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                gjc gjcVar = (gjc) this.P;
                khc khcVar = gjcVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) khcVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) khcVar.d).animate().cancel();
                TextView textView = (TextView) gjcVar.n.d;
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
        switch (this.O) {
            case 0:
                return super.getTranslationY() - ((e72) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                mla mlaVar = ((ila) this.P).d;
                super.onMeasure(i, k09.g(mlaVar.e, mlaVar.n - mlaVar.r.getPaddingTop(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.O) {
            case 0:
                super.setTranslationY(f + ((e72) this.P).e0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public r62(int i, ab3 ab3Var, ila ilaVar, Context context) {
        super(context, null, i, ab3Var);
        this.P = ilaVar;
    }

    public r62(e72 e72Var, Context context, nt4 nt4Var, z6c z6cVar) {
        super(context, nt4Var, 1, z6cVar);
        this.P = e72Var;
    }
}
