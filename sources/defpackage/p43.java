package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class p43 implements y43 {
    public final byte a;
    public final FrameLayout b;

    public p43(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                r43 r43Var = (r43) frameLayout;
                r43Var.d.invalidate();
                return r43Var.f.j();
            case 1:
                w43 w43Var = (w43) frameLayout;
                w43Var.e.invalidate();
                return w43Var.h.j();
            default:
                pc8 pc8Var = ((qc8) frameLayout).a;
                if (pc8Var != null) {
                    PhotoViewer photoViewer = ((cf8) pc8Var).a;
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
                ((r43) frameLayout).f.o();
                return;
            case 1:
                ((w43) frameLayout).h.o();
                return;
            default:
                ((qc8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r43) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((w43) frameLayout).h.a.g(1, true);
                return;
            default:
                ((qc8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                r43 r43Var = (r43) frameLayout;
                o43 o43Var = r43Var.f;
                boolean m = o43Var.m(-90.0f);
                o43Var.i();
                r43Var.d.invalidate();
                return m;
            case 1:
                w43 w43Var = (w43) frameLayout;
                o43 o43Var2 = w43Var.h;
                boolean m2 = o43Var2.m(-90.0f);
                o43Var2.i();
                w43Var.e.invalidate();
                return m2;
            default:
                pc8 pc8Var = ((qc8) frameLayout).a;
                if (pc8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((cf8) pc8Var).a;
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
                ((r43) frameLayout).f.k();
                return;
            case 1:
                ((w43) frameLayout).h.k();
                return;
            default:
                ((qc8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r43) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((w43) frameLayout).h.setRotation(f);
                return;
            default:
                qc8 qc8Var = (qc8) frameLayout;
                qc8Var.b.setRotation(f);
                pc8 pc8Var = qc8Var.a;
                if (pc8Var != null) {
                    ((cf8) pc8Var).b(false);
                    return;
                }
                return;
        }
    }
}
