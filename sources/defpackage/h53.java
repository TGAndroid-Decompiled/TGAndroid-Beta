package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class h53 implements q53 {
    public final byte a;
    public final FrameLayout b;

    public h53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j53 j53Var = (j53) frameLayout;
                j53Var.d.invalidate();
                return j53Var.f.j();
            case 1:
                o53 o53Var = (o53) frameLayout;
                o53Var.e.invalidate();
                return o53Var.h.j();
            default:
                ki8 ki8Var = ((li8) frameLayout).a;
                if (ki8Var != null) {
                    PhotoViewer photoViewer = ((vk8) ki8Var).a;
                    Drawable[] drawableArr = PhotoViewer.m9;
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
                ((j53) frameLayout).f.o();
                return;
            case 1:
                ((o53) frameLayout).h.o();
                return;
            default:
                ((li8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((j53) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((o53) frameLayout).h.a.g(1, true);
                return;
            default:
                ((li8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j53 j53Var = (j53) frameLayout;
                g53 g53Var = j53Var.f;
                boolean m = g53Var.m(-90.0f);
                g53Var.i();
                j53Var.d.invalidate();
                return m;
            case 1:
                o53 o53Var = (o53) frameLayout;
                g53 g53Var2 = o53Var.h;
                boolean m2 = g53Var2.m(-90.0f);
                g53Var2.i();
                o53Var.e.invalidate();
                return m2;
            default:
                ki8 ki8Var = ((li8) frameLayout).a;
                if (ki8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((vk8) ki8Var).a;
                Drawable[] drawableArr = PhotoViewer.m9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((j53) frameLayout).f.k();
                return;
            case 1:
                ((o53) frameLayout).h.k();
                return;
            default:
                ((li8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((j53) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((o53) frameLayout).h.setRotation(f);
                return;
            default:
                li8 li8Var = (li8) frameLayout;
                li8Var.b.setRotation(f);
                ki8 ki8Var = li8Var.a;
                if (ki8Var != null) {
                    ((vk8) ki8Var).b(false);
                    return;
                }
                return;
        }
    }
}
