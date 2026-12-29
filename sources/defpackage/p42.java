package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class p42 extends scb {
    public final byte O;
    public final Object P;

    public p42(xxe xxeVar, Context context, lp4 lp4Var) {
        super(context, lp4Var, 0, null);
        this.O = (byte) 3;
        this.P = xxeVar;
    }

    @Override
    public final void a() {
        switch (this.O) {
            case 2:
                invalidate();
                ((nsa) this.P).R0();
                return;
            default:
                super.a();
                return;
        }
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 3:
                super.e(z, z2);
                xxe xxeVar = (xxe) this.P;
                awe aweVar = xxeVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) aweVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) aweVar.d).animate().cancel();
                TextView textView = (TextView) xxeVar.n.d;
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
                return super.getTranslationY() - ((c52) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                wda wdaVar = ((sda) this.P).d;
                super.onMeasure(i, nu8.g(wdaVar.e, wdaVar.n - wdaVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((c52) this.P).e0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public p42(int i, y73 y73Var, sda sdaVar, Context context) {
        super(context, null, i, y73Var);
        this.O = (byte) 1;
        this.P = sdaVar;
    }

    public p42(FrameLayout frameLayout, Context context, lp4 lp4Var, ule uleVar, byte b) {
        super(context, lp4Var, 1, uleVar);
        this.O = b;
        this.P = frameLayout;
    }
}
