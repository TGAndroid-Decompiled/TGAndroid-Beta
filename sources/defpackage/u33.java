package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class u33 implements d43 {
    public final byte a;
    public final FrameLayout b;

    public u33(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                w33 w33Var = (w33) frameLayout;
                w33Var.d.invalidate();
                return w33Var.f.j();
            case 1:
                b43 b43Var = (b43) frameLayout;
                b43Var.e.invalidate();
                return b43Var.h.j();
            default:
                ob8 ob8Var = ((pb8) frameLayout).a;
                if (ob8Var != null) {
                    PhotoViewer photoViewer = ((be8) ob8Var).a;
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
                ((w33) frameLayout).f.o();
                return;
            case 1:
                ((b43) frameLayout).h.o();
                return;
            default:
                ((pb8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((w33) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((b43) frameLayout).h.a.g(1, true);
                return;
            default:
                ((pb8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                w33 w33Var = (w33) frameLayout;
                t33 t33Var = w33Var.f;
                boolean m = t33Var.m(-90.0f);
                t33Var.i();
                w33Var.d.invalidate();
                return m;
            case 1:
                b43 b43Var = (b43) frameLayout;
                t33 t33Var2 = b43Var.h;
                boolean m2 = t33Var2.m(-90.0f);
                t33Var2.i();
                b43Var.e.invalidate();
                return m2;
            default:
                ob8 ob8Var = ((pb8) frameLayout).a;
                if (ob8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((be8) ob8Var).a;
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
                ((w33) frameLayout).f.k();
                return;
            case 1:
                ((b43) frameLayout).h.k();
                return;
            default:
                ((pb8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((w33) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((b43) frameLayout).h.setRotation(f);
                return;
            default:
                pb8 pb8Var = (pb8) frameLayout;
                pb8Var.b.setRotation(f);
                ob8 ob8Var = pb8Var.a;
                if (ob8Var != null) {
                    ((be8) ob8Var).b(false);
                    return;
                }
                return;
        }
    }
}
