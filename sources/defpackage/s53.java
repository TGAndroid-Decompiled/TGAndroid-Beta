package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class s53 implements b63 {
    public final byte a;
    public final FrameLayout b;

    public s53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                u53 u53Var = (u53) frameLayout;
                u53Var.d.invalidate();
                return u53Var.f.j();
            case 1:
                z53 z53Var = (z53) frameLayout;
                z53Var.e.invalidate();
                return z53Var.h.j();
            default:
                dg8 dg8Var = ((eg8) frameLayout).a;
                if (dg8Var != null) {
                    PhotoViewer photoViewer = ((pi8) dg8Var).a;
                    Drawable[] drawableArr = PhotoViewer.f9;
                    return photoViewer.K();
                }
                return false;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u53) frameLayout).f.o();
                return;
            case 1:
                ((z53) frameLayout).h.o();
                return;
            default:
                ((eg8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u53) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((z53) frameLayout).h.a.g(1, true);
                return;
            default:
                ((eg8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                u53 u53Var = (u53) frameLayout;
                r53 r53Var = u53Var.f;
                boolean m = r53Var.m(-90.0f);
                r53Var.i();
                u53Var.d.invalidate();
                return m;
            case 1:
                z53 z53Var = (z53) frameLayout;
                r53 r53Var2 = z53Var.h;
                boolean m2 = r53Var2.m(-90.0f);
                r53Var2.i();
                z53Var.e.invalidate();
                return m2;
            default:
                dg8 dg8Var = ((eg8) frameLayout).a;
                if (dg8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((pi8) dg8Var).a;
                Drawable[] drawableArr = PhotoViewer.f9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u53) frameLayout).f.k();
                return;
            case 1:
                ((z53) frameLayout).h.k();
                return;
            default:
                ((eg8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u53) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((z53) frameLayout).h.setRotation(f);
                return;
            default:
                eg8 eg8Var = (eg8) frameLayout;
                eg8Var.b.setRotation(f);
                dg8 dg8Var = eg8Var.a;
                if (dg8Var != null) {
                    ((pi8) dg8Var).b(false);
                    return;
                }
                return;
        }
    }
}
