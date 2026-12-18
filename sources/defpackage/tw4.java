package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class tw4 extends f71 implements df4 {
    public final fo0 p0;
    public final f6c q0;
    public boolean r0;

    public tw4(Context context, f6c f6cVar) {
        super(f6cVar, context, true);
        this.p0 = new fo0(0, this, i83.h, 320L, true);
        this.q0 = f6cVar;
        f();
        setOutlineProvider(t2d.b);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        boolean o;
        this.r0 = true;
        f6c f6cVar = this.q0;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * cm.M(1.0f));
        setColor(lq2.f(f3, m(j6c.X5), m(j6c.xi)));
        setTextColor(lq2.f(f3, m(j6c.k7), m(j6c.Bi)));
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
        f6c f6cVar = this.q0;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        fo0 fo0Var = this.p0;
        if (fo0Var != null && this.r0) {
            try {
                float f = fo0Var.e;
                int f2 = lq2.f(f, m(j6c.X5), m(j6c.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(lq2.f(f, m(j6c.k7), m(j6c.Bi)));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void z0(float f, int i) {
    }
}
