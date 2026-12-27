package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class m62 extends hmb {
    public final byte O = 1;
    public final Object P;

    public m62(u3e u3eVar, Context context, it4 it4Var) {
        super(context, it4Var, 0, null);
        this.P = u3eVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                u3e u3eVar = (u3e) this.P;
                y1e y1eVar = u3eVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) y1eVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) y1eVar.d).animate().cancel();
                TextView textView = (TextView) u3eVar.n.d;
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
                return super.getTranslationY() - ((z62) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                ema emaVar = ((ama) this.P).d;
                super.onMeasure(i, g19.g(emaVar.e, emaVar.n - emaVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((z62) this.P).e0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public m62(int i, ua3 ua3Var, ama amaVar, Context context) {
        super(context, null, i, ua3Var);
        this.P = amaVar;
    }

    public m62(z62 z62Var, Context context, it4 it4Var, krd krdVar) {
        super(context, it4Var, 1, krdVar);
        this.P = z62Var;
    }
}
