package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class h73 implements q73 {
    public final byte a;
    public final FrameLayout b;

    public h73(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j73 j73Var = (j73) frameLayout;
                j73Var.d.invalidate();
                return j73Var.f.j();
            case 1:
                o73 o73Var = (o73) frameLayout;
                o73Var.e.invalidate();
                return o73Var.h.j();
            default:
                sn8 sn8Var = ((tn8) frameLayout).a;
                if (sn8Var != null) {
                    PhotoViewer photoViewer = ((dq8) sn8Var).a;
                    Drawable[] drawableArr = PhotoViewer.i9;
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
                ((j73) frameLayout).f.o();
                return;
            case 1:
                ((o73) frameLayout).h.o();
                return;
            default:
                ((tn8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((j73) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((o73) frameLayout).h.a.g(1, true);
                return;
            default:
                ((tn8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j73 j73Var = (j73) frameLayout;
                g73 g73Var = j73Var.f;
                boolean m = g73Var.m(-90.0f);
                g73Var.i();
                j73Var.d.invalidate();
                return m;
            case 1:
                o73 o73Var = (o73) frameLayout;
                g73 g73Var2 = o73Var.h;
                boolean m2 = g73Var2.m(-90.0f);
                g73Var2.i();
                o73Var.e.invalidate();
                return m2;
            default:
                sn8 sn8Var = ((tn8) frameLayout).a;
                if (sn8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dq8) sn8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.J(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((j73) frameLayout).f.k();
                return;
            case 1:
                ((o73) frameLayout).h.k();
                return;
            default:
                ((tn8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((j73) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((o73) frameLayout).h.setRotation(f);
                return;
            default:
                tn8 tn8Var = (tn8) frameLayout;
                tn8Var.b.setRotation(f);
                sn8 sn8Var = tn8Var.a;
                if (sn8Var != null) {
                    ((dq8) sn8Var).b(false);
                    return;
                }
                return;
        }
    }
}
