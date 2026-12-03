package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class q42 extends t8b {
    public final byte L = 1;
    public final Object M;

    public q42(r5c r5cVar, Context context, mn4 mn4Var) {
        super(context, mn4Var, 0, null);
        this.M = r5cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                r5c r5cVar = (r5c) this.M;
                u3c u3cVar = r5cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) u3cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) u3cVar.d).animate().cancel();
                TextView textView = (TextView) r5cVar.n.d;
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
                return super.getTranslationY() - ((d52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                k9a k9aVar = ((g9a) this.M).d;
                super.onMeasure(i, op8.f(k9aVar.e, k9aVar.n - k9aVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((d52) this.M).b0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public q42(int i, x73 x73Var, g9a g9aVar, Context context) {
        super(context, null, i, x73Var);
        this.M = g9aVar;
    }

    public q42(d52 d52Var, Context context, mn4 mn4Var, stb stbVar) {
        super(context, mn4Var, 1, stbVar);
        this.M = d52Var;
    }
}
