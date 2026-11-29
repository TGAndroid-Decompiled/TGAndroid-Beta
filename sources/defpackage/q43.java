package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class q43 implements z43 {
    public final byte a;
    public final FrameLayout b;

    public q43(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s43 s43Var = (s43) frameLayout;
                s43Var.d.invalidate();
                return s43Var.f.j();
            case 1:
                x43 x43Var = (x43) frameLayout;
                x43Var.e.invalidate();
                return x43Var.h.j();
            default:
                sa8 sa8Var = ((ta8) frameLayout).a;
                if (sa8Var != null) {
                    PhotoViewer photoViewer = ((dd8) sa8Var).a;
                    Drawable[] drawableArr = PhotoViewer.e9;
                    return photoViewer.J();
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
                ((s43) frameLayout).f.o();
                return;
            case 1:
                ((x43) frameLayout).h.o();
                return;
            default:
                ((ta8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s43) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((x43) frameLayout).h.a.g(1, true);
                return;
            default:
                ((ta8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s43 s43Var = (s43) frameLayout;
                p43 p43Var = s43Var.f;
                boolean m = p43Var.m(-90.0f);
                p43Var.i();
                s43Var.d.invalidate();
                return m;
            case 1:
                x43 x43Var = (x43) frameLayout;
                p43 p43Var2 = x43Var.h;
                boolean m2 = p43Var2.m(-90.0f);
                p43Var2.i();
                x43Var.e.invalidate();
                return m2;
            default:
                sa8 sa8Var = ((ta8) frameLayout).a;
                if (sa8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dd8) sa8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s43) frameLayout).f.k();
                return;
            case 1:
                ((x43) frameLayout).h.k();
                return;
            default:
                ((ta8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s43) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((x43) frameLayout).h.setRotation(f);
                return;
            default:
                ta8 ta8Var = (ta8) frameLayout;
                ta8Var.b.setRotation(f);
                sa8 sa8Var = ta8Var.a;
                if (sa8Var != null) {
                    ((dd8) sa8Var).b(false);
                    return;
                }
                return;
        }
    }
}
