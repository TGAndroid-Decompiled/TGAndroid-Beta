package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class sr4 extends a61 implements ta4 {
    public final cn0 m0;
    public final stb n0;
    public boolean o0;

    public sr4(Context context, stb stbVar) {
        super(stbVar, context, true);
        this.m0 = new cn0(0, this, j63.h, 320L, true);
        this.n0 = stbVar;
        f();
        setOutlineProvider(aoc.b);
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        boolean o;
        this.o0 = true;
        stb stbVar = this.n0;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = xtb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * ol.M(1.0f));
        setColor(lo2.f(f3, m(xtb.d6), m(xtb.Fi)));
        setTextColor(lo2.f(f3, m(xtb.q7), m(xtb.Ji)));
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
        stb stbVar = this.n0;
        if (stbVar != null) {
            return stbVar.i(i);
        }
        return xtb.w0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        cn0 cn0Var = this.m0;
        if (cn0Var != null && this.o0) {
            try {
                float f = cn0Var.e;
                int f2 = lo2.f(f, m(xtb.d6), m(xtb.Fi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(lo2.f(f, m(xtb.q7), m(xtb.Ji)));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
