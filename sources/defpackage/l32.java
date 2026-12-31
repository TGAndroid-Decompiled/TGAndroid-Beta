package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class l32 extends r5b {
    public final byte O;
    public final Object P;

    public l32(l6f l6fVar, Context context, zm4 zm4Var) {
        super(context, zm4Var, 0, null);
        this.O = (byte) 3;
        this.P = l6fVar;
    }

    @Override
    public final void a() {
        switch (this.O) {
            case 2:
                invalidate();
                ((tla) this.P).R0();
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
                l6f l6fVar = (l6f) this.P;
                w4f w4fVar = l6fVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) w4fVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) w4fVar.d).animate().cancel();
                TextView textView = (TextView) l6fVar.n.d;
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
                return super.getTranslationY() - ((y32) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                u7a u7aVar = (u7a) ((st) this.P).e;
                super.onMeasure(i, qp8.g(u7aVar.e, u7aVar.n - u7aVar.r.getPaddingTop(), 1073741824));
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
                super.setTranslationY(f + ((y32) this.P).e0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public l32(int i, st stVar, j63 j63Var, Context context) {
        super(context, null, i, j63Var);
        this.O = (byte) 1;
        this.P = stVar;
    }

    public l32(FrameLayout frameLayout, Context context, zm4 zm4Var, wue wueVar, byte b) {
        super(context, zm4Var, 1, wueVar);
        this.O = b;
        this.P = frameLayout;
    }
}
