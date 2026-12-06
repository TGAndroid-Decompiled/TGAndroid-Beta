package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class m53 implements v53 {
    public final byte a;
    public final FrameLayout b;

    public m53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                o53 o53Var = (o53) frameLayout;
                o53Var.d.invalidate();
                return o53Var.f.j();
            case 1:
                t53 t53Var = (t53) frameLayout;
                t53Var.e.invalidate();
                return t53Var.h.j();
            default:
                ye8 ye8Var = ((ze8) frameLayout).a;
                if (ye8Var != null) {
                    PhotoViewer photoViewer = ((kh8) ye8Var).a;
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
                ((o53) frameLayout).f.o();
                return;
            case 1:
                ((t53) frameLayout).h.o();
                return;
            default:
                ((ze8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((o53) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((t53) frameLayout).h.a.g(1, true);
                return;
            default:
                ((ze8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                o53 o53Var = (o53) frameLayout;
                l53 l53Var = o53Var.f;
                boolean m = l53Var.m(-90.0f);
                l53Var.i();
                o53Var.d.invalidate();
                return m;
            case 1:
                t53 t53Var = (t53) frameLayout;
                l53 l53Var2 = t53Var.h;
                boolean m2 = l53Var2.m(-90.0f);
                l53Var2.i();
                t53Var.e.invalidate();
                return m2;
            default:
                ye8 ye8Var = ((ze8) frameLayout).a;
                if (ye8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((kh8) ye8Var).a;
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
                ((o53) frameLayout).f.k();
                return;
            case 1:
                ((t53) frameLayout).h.k();
                return;
            default:
                ((ze8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((o53) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((t53) frameLayout).h.setRotation(f);
                return;
            default:
                ze8 ze8Var = (ze8) frameLayout;
                ze8Var.b.setRotation(f);
                ye8 ye8Var = ze8Var.a;
                if (ye8Var != null) {
                    ((kh8) ye8Var).b(false);
                    return;
                }
                return;
        }
    }
}
