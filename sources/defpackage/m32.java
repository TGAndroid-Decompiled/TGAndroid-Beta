package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class m32 extends o5b {
    public final byte L = 1;
    public final Object M;

    public m32(k2c k2cVar, Context context, pl4 pl4Var) {
        super(context, pl4Var, 0, null);
        this.M = k2cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                k2c k2cVar = (k2c) this.M;
                l0c l0cVar = k2cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) l0cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) l0cVar.d).animate().cancel();
                TextView textView = (TextView) k2cVar.n.d;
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
                k6a k6aVar = ((g6a) this.M).d;
                super.onMeasure(i, km8.f(k6aVar.e, k6aVar.n - k6aVar.r.getPaddingTop(), 1073741824));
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

    public m32(int i, g63 g63Var, g6a g6aVar, Context context) {
        super(context, null, i, g63Var);
        this.M = g6aVar;
    }

    public m32(z32 z32Var, Context context, pl4 pl4Var, kqb kqbVar) {
        super(context, pl4Var, 1, kqbVar);
        this.M = z32Var;
    }
}
