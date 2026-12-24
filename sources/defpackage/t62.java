package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class t62 extends omb {
    public final byte O = 1;
    public final Object P;

    public t62(qkc qkcVar, Context context, pt4 pt4Var) {
        super(context, pt4Var, 0, null);
        this.P = qkcVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                qkc qkcVar = (qkc) this.P;
                uic uicVar = qkcVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) uicVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) uicVar.d).animate().cancel();
                TextView textView = (TextView) qkcVar.n.d;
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
                return super.getTranslationY() - ((g72) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                mma mmaVar = ((ima) this.P).d;
                super.onMeasure(i, j19.g(mmaVar.e, mmaVar.n - mmaVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((g72) this.P).e0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public t62(int i, cb3 cb3Var, ima imaVar, Context context) {
        super(context, null, i, cb3Var);
        this.P = imaVar;
    }

    public t62(g72 g72Var, Context context, pt4 pt4Var, h8c h8cVar) {
        super(context, pt4Var, 1, h8cVar);
        this.P = g72Var;
    }
}
