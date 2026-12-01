package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class c42 extends z7b {
    public final byte L = 1;
    public final Object M;

    public c42(w4c w4cVar, Context context, sm4 sm4Var) {
        super(context, sm4Var, 0, null);
        this.M = w4cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                w4c w4cVar = (w4c) this.M;
                z2c z2cVar = w4cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) z2cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) z2cVar.d).animate().cancel();
                TextView textView = (TextView) w4cVar.n.d;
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
                u8a u8aVar = ((q8a) this.M).d;
                super.onMeasure(i, yo8.f(u8aVar.e, u8aVar.n - u8aVar.r.getPaddingTop(), 1073741824));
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

    public c42(int i, d73 d73Var, q8a q8aVar, Context context) {
        super(context, null, i, d73Var);
        this.M = q8aVar;
    }

    public c42(p42 p42Var, Context context, sm4 sm4Var, ysb ysbVar) {
        super(context, sm4Var, 1, ysbVar);
        this.M = p42Var;
    }
}
