package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class fr4 extends k61 implements ka4 {
    public final zn0 p0;
    public final wue q0;
    public boolean r0;

    public fr4(Context context, wue wueVar) {
        super(wueVar, context, true);
        this.p0 = new zn0(0, this, t43.h, 320L, true);
        this.q0 = wueVar;
        f();
        setOutlineProvider(yqf.b);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        boolean o;
        this.r0 = true;
        wue wueVar = this.q0;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * pm.M(1.0f));
        setColor(en2.f(f3, m(ave.X5), m(ave.xi)));
        setTextColor(en2.f(f3, m(ave.k7), m(ave.Bi)));
        if (Build.VERSION.SDK_INT >= 28) {
            if (o) {
                setOutlineAmbientShadowColor(553648127);
                setOutlineSpotShadowColor(553648127);
                return;
            }
            setOutlineAmbientShadowColor(1610612736);
            setOutlineSpotShadowColor(1610612736);
        }
    }

    public final int m(int i) {
        wue wueVar = this.q0;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        zn0 zn0Var = this.p0;
        if (zn0Var != null && this.r0) {
            try {
                float f = zn0Var.e;
                int f2 = en2.f(f, m(ave.X5), m(ave.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(en2.f(f, m(ave.k7), m(ave.Bi)));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final void G0(float f, int i) {
    }
}
