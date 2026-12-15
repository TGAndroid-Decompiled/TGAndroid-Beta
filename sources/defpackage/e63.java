package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class e63 implements n63 {
    public final byte a;
    public final FrameLayout b;

    public e63(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                g63 g63Var = (g63) frameLayout;
                g63Var.d.invalidate();
                return g63Var.f.j();
            case 1:
                l63 l63Var = (l63) frameLayout;
                l63Var.e.invalidate();
                return l63Var.h.j();
            default:
                wg8 wg8Var = ((xg8) frameLayout).a;
                if (wg8Var != null) {
                    PhotoViewer photoViewer = ((hj8) wg8Var).a;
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
                ((g63) frameLayout).f.o();
                return;
            case 1:
                ((l63) frameLayout).h.o();
                return;
            default:
                ((xg8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((g63) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((l63) frameLayout).h.a.g(1, true);
                return;
            default:
                ((xg8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                g63 g63Var = (g63) frameLayout;
                d63 d63Var = g63Var.f;
                boolean m = d63Var.m(-90.0f);
                d63Var.i();
                g63Var.d.invalidate();
                return m;
            case 1:
                l63 l63Var = (l63) frameLayout;
                d63 d63Var2 = l63Var.h;
                boolean m2 = d63Var2.m(-90.0f);
                d63Var2.i();
                l63Var.e.invalidate();
                return m2;
            default:
                wg8 wg8Var = ((xg8) frameLayout).a;
                if (wg8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((hj8) wg8Var).a;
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
                ((g63) frameLayout).f.k();
                return;
            case 1:
                ((l63) frameLayout).h.k();
                return;
            default:
                ((xg8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((g63) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((l63) frameLayout).h.setRotation(f);
                return;
            default:
                xg8 xg8Var = (xg8) frameLayout;
                xg8Var.b.setRotation(f);
                wg8 wg8Var = xg8Var.a;
                if (wg8Var != null) {
                    ((hj8) wg8Var).b(false);
                    return;
                }
                return;
        }
    }
}
