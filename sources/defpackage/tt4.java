package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class tt4 extends w61 implements lc4 {
    public final fo0 p0;
    public final ule q0;
    public boolean r0;

    public tt4(Context context, ule uleVar) {
        super(uleVar, context, true);
        this.p0 = new fo0(0, this, i63.h, 320L, true);
        this.q0 = uleVar;
        f();
        setOutlineProvider(uif.b);
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        boolean o;
        this.r0 = true;
        ule uleVar = this.q0;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * nm.M(1.0f));
        setColor(so2.f(f3, m(yle.X5), m(yle.xi)));
        setTextColor(so2.f(f3, m(yle.k7), m(yle.Bi)));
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
        ule uleVar = this.q0;
        if (uleVar != null) {
            return uleVar.h(i);
        }
        return yle.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        fo0 fo0Var = this.p0;
        if (fo0Var != null && this.r0) {
            try {
                float f = fo0Var.e;
                int f2 = so2.f(f, m(yle.X5), m(yle.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(so2.f(f, m(yle.k7), m(yle.Bi)));
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void V(float f, int i) {
    }
}
