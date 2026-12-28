package defpackage;

import android.view.View;
public final class dj1 implements d8f {
    public final byte a;
    public final hj1 b;

    public dj1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override
    public final void a(Object obj) {
        s1d s1dVar;
        byte b = this.a;
        hj1 hj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof bme) {
                    view.setBackgroundColor(aje.u0(aje.c5, hj1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof bme) {
                    bme bmeVar = (bme) view;
                    if (bmeVar.K.a.b) {
                        s1dVar = null;
                    } else {
                        s1dVar = hj1Var.w;
                    }
                    bmeVar.setFallbackWallpaper(s1dVar);
                    return;
                }
                return;
        }
    }
}
