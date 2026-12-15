package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class us4 extends o61 implements nb4 {
    public final on0 m0;
    public final rxb n0;
    public boolean o0;

    public us4(Context context, rxb rxbVar) {
        super(rxbVar, context, true);
        this.m0 = new on0(0, this, f73.h, 320L, true);
        this.n0 = rxbVar;
        f();
        setOutlineProvider(zrc.b);
    }

    public final int m(int i) {
        rxb rxbVar = this.n0;
        if (rxbVar != null) {
            return rxbVar.i(i);
        }
        return vxb.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        on0 on0Var = this.m0;
        if (on0Var != null && this.o0) {
            try {
                float f = on0Var.e;
                int f2 = hp2.f(f, m(vxb.X5), m(vxb.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(hp2.f(f, m(vxb.k7), m(vxb.Bi)));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        boolean o;
        this.o0 = true;
        rxb rxbVar = this.n0;
        if (rxbVar != null) {
            o = rxbVar.a();
        } else {
            o = vxb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * bm.M(1.0f));
        setColor(hp2.f(f3, m(vxb.X5), m(vxb.xi)));
        setTextColor(hp2.f(f3, m(vxb.k7), m(vxb.Bi)));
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
    public final void F(float f, int i) {
    }
}
