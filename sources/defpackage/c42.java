package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class c42 extends a8b {
    public final byte L = 1;
    public final Object M;

    public c42(y4c y4cVar, Context context, rm4 rm4Var) {
        super(context, rm4Var, 0, null);
        this.M = y4cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                y4c y4cVar = (y4c) this.M;
                b3c b3cVar = y4cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) b3cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) b3cVar.d).animate().cancel();
                TextView textView = (TextView) y4cVar.n.d;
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
                v8a v8aVar = ((r8a) this.M).d;
                super.onMeasure(i, zo8.f(v8aVar.e, v8aVar.n - v8aVar.r.getPaddingTop(), 1073741824));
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

    public c42(int i, d73 d73Var, r8a r8aVar, Context context) {
        super(context, null, i, d73Var);
        this.M = r8aVar;
    }

    public c42(p42 p42Var, Context context, rm4 rm4Var, atb atbVar) {
        super(context, rm4Var, 1, atbVar);
        this.M = p42Var;
    }
}
