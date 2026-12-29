package defpackage;

import android.view.View;
public final class ej1 implements ubf {
    public final byte a;
    public final ij1 b;

    public ej1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override
    public final void a(Object obj) {
        m4d m4dVar;
        byte b = this.a;
        ij1 ij1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof zoe) {
                    view.setBackgroundColor(yle.u0(yle.c5, ij1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof zoe) {
                    zoe zoeVar = (zoe) view;
                    if (zoeVar.K.a.b) {
                        m4dVar = null;
                    } else {
                        m4dVar = ij1Var.w;
                    }
                    zoeVar.setFallbackWallpaper(m4dVar);
                    return;
                }
                return;
        }
    }
}
