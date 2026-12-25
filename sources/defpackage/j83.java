package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class j83 implements s83 {
    public final byte a;
    public final FrameLayout b;

    public j83(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                l83 l83Var = (l83) frameLayout;
                l83Var.d.invalidate();
                return l83Var.f.j();
            case 1:
                q83 q83Var = (q83) frameLayout;
                q83Var.e.invalidate();
                return q83Var.h.j();
            default:
                eo8 eo8Var = ((fo8) frameLayout).a;
                if (eo8Var != null) {
                    PhotoViewer photoViewer = ((rq8) eo8Var).a;
                    Drawable[] drawableArr = PhotoViewer.i9;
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
                ((l83) frameLayout).f.o();
                return;
            case 1:
                ((q83) frameLayout).h.o();
                return;
            default:
                ((fo8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((l83) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((q83) frameLayout).h.a.g(1, true);
                return;
            default:
                ((fo8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                l83 l83Var = (l83) frameLayout;
                i83 i83Var = l83Var.f;
                boolean m = i83Var.m(-90.0f);
                i83Var.i();
                l83Var.d.invalidate();
                return m;
            case 1:
                q83 q83Var = (q83) frameLayout;
                i83 i83Var2 = q83Var.h;
                boolean m2 = i83Var2.m(-90.0f);
                i83Var2.i();
                q83Var.e.invalidate();
                return m2;
            default:
                eo8 eo8Var = ((fo8) frameLayout).a;
                if (eo8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((rq8) eo8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((l83) frameLayout).f.k();
                return;
            case 1:
                ((q83) frameLayout).h.k();
                return;
            default:
                ((fo8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((l83) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((q83) frameLayout).h.setRotation(f);
                return;
            default:
                fo8 fo8Var = (fo8) frameLayout;
                fo8Var.b.setRotation(f);
                eo8 eo8Var = fo8Var.a;
                if (eo8Var != null) {
                    ((rq8) eo8Var).b(false);
                    return;
                }
                return;
        }
    }
}
