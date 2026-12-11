package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class hs4 extends l61 implements za4 {
    public final on0 m0;
    public final ewb n0;
    public boolean o0;

    public hs4(Context context, ewb ewbVar) {
        super(ewbVar, context, true);
        this.m0 = new on0(0, this, r63.h, 320L, true);
        this.n0 = ewbVar;
        f();
        setOutlineProvider(gqc.b);
    }

    public final int m(int i) {
        ewb ewbVar = this.n0;
        if (ewbVar != null) {
            return ewbVar.j(i);
        }
        return jwb.x0(null, i, false);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        boolean o;
        this.o0 = true;
        ewb ewbVar = this.n0;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * am.M(1.0f));
        setColor(vo2.f(f3, m(jwb.d6), m(jwb.Di)));
        setTextColor(vo2.f(f3, m(jwb.q7), m(jwb.Hi)));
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

    @Override
    public final void updateColors() {
        super.updateColors();
        on0 on0Var = this.m0;
        if (on0Var != null && this.o0) {
            try {
                float f = on0Var.e;
                int f2 = vo2.f(f, m(jwb.d6), m(jwb.Di));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(vo2.f(f, m(jwb.q7), m(jwb.Hi)));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void I(float f, int i) {
    }
}
