package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class i53 implements r53 {
    public final byte a;
    public final FrameLayout b;

    public i53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                k53 k53Var = (k53) frameLayout;
                k53Var.d.invalidate();
                return k53Var.f.j();
            case 1:
                p53 p53Var = (p53) frameLayout;
                p53Var.e.invalidate();
                return p53Var.h.j();
            default:
                jd8 jd8Var = ((kd8) frameLayout).a;
                if (jd8Var != null) {
                    PhotoViewer photoViewer = ((vf8) jd8Var).a;
                    Drawable[] drawableArr = PhotoViewer.e9;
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
                ((k53) frameLayout).f.o();
                return;
            case 1:
                ((p53) frameLayout).h.o();
                return;
            default:
                ((kd8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((k53) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((p53) frameLayout).h.a.g(1, true);
                return;
            default:
                ((kd8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                k53 k53Var = (k53) frameLayout;
                h53 h53Var = k53Var.f;
                boolean m = h53Var.m(-90.0f);
                h53Var.i();
                k53Var.d.invalidate();
                return m;
            case 1:
                p53 p53Var = (p53) frameLayout;
                h53 h53Var2 = p53Var.h;
                boolean m2 = h53Var2.m(-90.0f);
                h53Var2.i();
                p53Var.e.invalidate();
                return m2;
            default:
                jd8 jd8Var = ((kd8) frameLayout).a;
                if (jd8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((vf8) jd8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((k53) frameLayout).f.k();
                return;
            case 1:
                ((p53) frameLayout).h.k();
                return;
            default:
                ((kd8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((k53) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((p53) frameLayout).h.setRotation(f);
                return;
            default:
                kd8 kd8Var = (kd8) frameLayout;
                kd8Var.b.setRotation(f);
                jd8 jd8Var = kd8Var.a;
                if (jd8Var != null) {
                    ((vf8) jd8Var).b(false);
                    return;
                }
                return;
        }
    }
}
