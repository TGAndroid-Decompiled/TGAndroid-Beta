package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class bs4 extends b61 implements sa4 {
    public final dn0 m0;
    public final hvb n0;
    public boolean o0;

    public bs4(Context context, hvb hvbVar) {
        super(hvbVar, context, true);
        this.m0 = new dn0(0, this, j63.h, 320L, true);
        this.n0 = hvbVar;
        f();
        setOutlineProvider(ppc.b);
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        boolean o;
        this.o0 = true;
        hvb hvbVar = this.n0;
        if (hvbVar != null) {
            o = hvbVar.b();
        } else {
            o = lvb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * pl.M(1.0f));
        setColor(mo2.f(f3, m(lvb.d6), m(lvb.Fi)));
        setTextColor(mo2.f(f3, m(lvb.q7), m(lvb.Ji)));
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
        hvb hvbVar = this.n0;
        if (hvbVar != null) {
            return hvbVar.i(i);
        }
        return lvb.w0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        dn0 dn0Var = this.m0;
        if (dn0Var != null && this.o0) {
            try {
                float f = dn0Var.e;
                int f2 = mo2.f(f, m(lvb.d6), m(lvb.Fi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(mo2.f(f, m(lvb.q7), m(lvb.Ji)));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
