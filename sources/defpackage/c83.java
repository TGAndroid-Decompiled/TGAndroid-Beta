package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class c83 implements l83 {
    public final byte a;
    public final FrameLayout b;

    public c83(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                e83 e83Var = (e83) frameLayout;
                e83Var.d.invalidate();
                return e83Var.f.j();
            case 1:
                j83 j83Var = (j83) frameLayout;
                j83Var.e.invalidate();
                return j83Var.h.j();
            default:
                ap8 ap8Var = ((bp8) frameLayout).a;
                if (ap8Var != null) {
                    PhotoViewer photoViewer = ((mr8) ap8Var).a;
                    Drawable[] drawableArr = PhotoViewer.i9;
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
                ((e83) frameLayout).f.o();
                return;
            case 1:
                ((j83) frameLayout).h.o();
                return;
            default:
                ((bp8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((e83) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((j83) frameLayout).h.a.g(1, true);
                return;
            default:
                ((bp8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                e83 e83Var = (e83) frameLayout;
                b83 b83Var = e83Var.f;
                boolean m = b83Var.m(-90.0f);
                b83Var.i();
                e83Var.d.invalidate();
                return m;
            case 1:
                j83 j83Var = (j83) frameLayout;
                b83 b83Var2 = j83Var.h;
                boolean m2 = b83Var2.m(-90.0f);
                b83Var2.i();
                j83Var.e.invalidate();
                return m2;
            default:
                ap8 ap8Var = ((bp8) frameLayout).a;
                if (ap8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((mr8) ap8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((e83) frameLayout).f.k();
                return;
            case 1:
                ((j83) frameLayout).h.k();
                return;
            default:
                ((bp8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((e83) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((j83) frameLayout).h.setRotation(f);
                return;
            default:
                bp8 bp8Var = (bp8) frameLayout;
                bp8Var.b.setRotation(f);
                ap8 ap8Var = bp8Var.a;
                if (ap8Var != null) {
                    ((mr8) ap8Var).b(false);
                    return;
                }
                return;
        }
    }
}
