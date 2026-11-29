package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class cq4 extends c61 implements v94 {
    public final fn0 m0;
    public final wqb n0;
    public boolean o0;

    public cq4(Context context, wqb wqbVar) {
        super(wqbVar, context, true);
        this.m0 = new fn0(0, this, r53.h, 320L, true);
        this.n0 = wqbVar;
        f();
        setOutlineProvider(blc.b);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        boolean o;
        this.o0 = true;
        wqb wqbVar = this.n0;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * hm.L(1.0f));
        setColor(co2.f(f3, m(brb.d6), m(brb.Fi)));
        setTextColor(co2.f(f3, m(brb.q7), m(brb.Ji)));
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
        wqb wqbVar = this.n0;
        if (wqbVar != null) {
            return wqbVar.h(i);
        }
        return brb.w0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        fn0 fn0Var = this.m0;
        if (fn0Var != null && this.o0) {
            try {
                float f = fn0Var.e;
                int f2 = co2.f(f, m(brb.d6), m(brb.Fi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(co2.f(f, m(brb.q7), m(brb.Ji)));
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
