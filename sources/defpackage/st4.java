package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class st4 extends v61 implements kc4 {
    public final fo0 p0;
    public final wie q0;
    public boolean r0;

    public st4(Context context, wie wieVar) {
        super(wieVar, context, true);
        this.p0 = new fo0(0, this, h63.h, 320L, true);
        this.q0 = wieVar;
        f();
        setOutlineProvider(xef.b);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        boolean o;
        this.r0 = true;
        wie wieVar = this.q0;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * nm.M(1.0f));
        setColor(ro2.f(f3, m(aje.X5), m(aje.xi)));
        setTextColor(ro2.f(f3, m(aje.k7), m(aje.Bi)));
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
        wie wieVar = this.q0;
        if (wieVar != null) {
            return wieVar.h(i);
        }
        return aje.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        fo0 fo0Var = this.p0;
        if (fo0Var != null && this.r0) {
            try {
                float f = fo0Var.e;
                int f2 = ro2.f(f, m(aje.X5), m(aje.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(ro2.f(f, m(aje.k7), m(aje.Bi)));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final void a0(float f, int i) {
    }
}
