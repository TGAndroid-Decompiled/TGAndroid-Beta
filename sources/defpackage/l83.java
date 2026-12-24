package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class l83 implements u83 {
    public final byte a;
    public final FrameLayout b;

    public l83(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                n83 n83Var = (n83) frameLayout;
                n83Var.d.invalidate();
                return n83Var.f.j();
            case 1:
                s83 s83Var = (s83) frameLayout;
                s83Var.e.invalidate();
                return s83Var.h.j();
            default:
                ep8 ep8Var = ((fp8) frameLayout).a;
                if (ep8Var != null) {
                    PhotoViewer photoViewer = ((rr8) ep8Var).a;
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
                ((n83) frameLayout).f.o();
                return;
            case 1:
                ((s83) frameLayout).h.o();
                return;
            default:
                ((fp8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((n83) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((s83) frameLayout).h.a.g(1, true);
                return;
            default:
                ((fp8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                n83 n83Var = (n83) frameLayout;
                k83 k83Var = n83Var.f;
                boolean m = k83Var.m(-90.0f);
                k83Var.i();
                n83Var.d.invalidate();
                return m;
            case 1:
                s83 s83Var = (s83) frameLayout;
                k83 k83Var2 = s83Var.h;
                boolean m2 = k83Var2.m(-90.0f);
                k83Var2.i();
                s83Var.e.invalidate();
                return m2;
            default:
                ep8 ep8Var = ((fp8) frameLayout).a;
                if (ep8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((rr8) ep8Var).a;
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
                ((n83) frameLayout).f.k();
                return;
            case 1:
                ((s83) frameLayout).h.k();
                return;
            default:
                ((fp8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((n83) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((s83) frameLayout).h.setRotation(f);
                return;
            default:
                fp8 fp8Var = (fp8) frameLayout;
                fp8Var.b.setRotation(f);
                ep8 ep8Var = fp8Var.a;
                if (ep8Var != null) {
                    ((rr8) ep8Var).b(false);
                    return;
                }
                return;
        }
    }
}
