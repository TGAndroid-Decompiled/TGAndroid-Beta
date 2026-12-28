package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class o42 extends zab {
    public final byte O;
    public final Object P;

    public o42(uue uueVar, Context context, kp4 kp4Var) {
        super(context, kp4Var, 0, null);
        this.O = (byte) 3;
        this.P = uueVar;
    }

    @Override
    public final void a() {
        switch (this.O) {
            case 2:
                invalidate();
                ((uqa) this.P).R0();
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
                uue uueVar = (uue) this.P;
                xse xseVar = uueVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) xseVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) xseVar.d).animate().cancel();
                TextView textView = (TextView) uueVar.n.d;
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
                return super.getTranslationY() - ((b52) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                cca ccaVar = ((yba) this.P).d;
                super.onMeasure(i, vs8.g(ccaVar.e, ccaVar.n - ccaVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((b52) this.P).e0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public o42(int i, x73 x73Var, yba ybaVar, Context context) {
        super(context, null, i, x73Var);
        this.O = (byte) 1;
        this.P = ybaVar;
    }

    public o42(FrameLayout frameLayout, Context context, kp4 kp4Var, wie wieVar, byte b) {
        super(context, kp4Var, 1, wieVar);
        this.O = b;
        this.P = frameLayout;
    }
}
