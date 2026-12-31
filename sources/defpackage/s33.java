package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class s33 implements b43 {
    public final byte a;
    public final FrameLayout b;

    public s33(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                u33 u33Var = (u33) frameLayout;
                u33Var.d.invalidate();
                return u33Var.f.j();
            case 1:
                z33 z33Var = (z33) frameLayout;
                z33Var.e.invalidate();
                return z33Var.h.j();
            default:
                od8 od8Var = ((pd8) frameLayout).a;
                if (od8Var != null) {
                    PhotoViewer photoViewer = ((ng8) od8Var).a;
                    Drawable[] drawableArr = PhotoViewer.m9;
                    return photoViewer.I();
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
                ((u33) frameLayout).f.o();
                return;
            case 1:
                ((z33) frameLayout).h.o();
                return;
            default:
                ((pd8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u33) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((z33) frameLayout).h.a.g(1, true);
                return;
            default:
                ((pd8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                u33 u33Var = (u33) frameLayout;
                r33 r33Var = u33Var.f;
                boolean m = r33Var.m(-90.0f);
                r33Var.i();
                u33Var.d.invalidate();
                return m;
            case 1:
                z33 z33Var = (z33) frameLayout;
                r33 r33Var2 = z33Var.h;
                boolean m2 = r33Var2.m(-90.0f);
                r33Var2.i();
                z33Var.e.invalidate();
                return m2;
            default:
                od8 od8Var = ((pd8) frameLayout).a;
                if (od8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((ng8) od8Var).a;
                Drawable[] drawableArr = PhotoViewer.m9;
                return photoViewer.J(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u33) frameLayout).f.k();
                return;
            case 1:
                ((z33) frameLayout).h.k();
                return;
            default:
                ((pd8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u33) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((z33) frameLayout).h.setRotation(f);
                return;
            default:
                pd8 pd8Var = (pd8) frameLayout;
                pd8Var.b.setRotation(f);
                od8 od8Var = pd8Var.a;
                if (od8Var != null) {
                    ((ng8) od8Var).a(false);
                    return;
                }
                return;
        }
    }
}
