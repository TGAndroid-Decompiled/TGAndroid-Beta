package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class f51 extends GestureDetector.SimpleOnGestureListener {
    public final u41 a;
    public final g41 b;

    public f51(g41 g41Var, u41 u41Var) {
        this.b = g41Var;
        this.a = u41Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        g41 g41Var = this.b;
        if (g41Var.s) {
            return false;
        }
        kt4 kt4Var = u41.IN_OUT_OFFSET_Y;
        u41 u41Var = this.a;
        g41Var.w = u41Var.c(true);
        g41Var.x = u41Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        g41 g41Var = this.b;
        if ((i < 0 && g41Var.w) || (f > 0.0f && g41Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        u41 u41Var = this.a;
        z8b z8bVar = new z8b(u41Var, z8b.o, signum * u41Var.getWidth() * 2.0f);
        if (!z) {
            z8bVar.a(new fz3(this) {
                public final f51 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(z8b z8bVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    f51 f51Var = this.b;
                    switch (b) {
                        case 0:
                            f51Var.b.H.b();
                            return;
                        default:
                            f51Var.b.H.b();
                            return;
                    }
                }
            });
            z8bVar.b(new y30(u41Var, (byte) 2));
        }
        z8bVar.m.a(1.0f);
        z8bVar.m.b(100.0f);
        z8bVar.a = f;
        z8bVar.h();
        if (z) {
            z8b z8bVar2 = new z8b((Object) u41Var, (kt4) z8b.v, 0.0f);
            z8bVar2.a(new fz3(this) {
                public final f51 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(z8b z8bVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    f51 f51Var = this.b;
                    switch (b) {
                        case 0:
                            f51Var.b.H.b();
                            return;
                        default:
                            f51Var.b.H.b();
                            return;
                    }
                }
            });
            z8bVar2.b(new Object());
            z8bVar.m.a(1.0f);
            z8bVar.m.b(10.0f);
            z8bVar.a = f;
            z8bVar2.h();
        }
        g41Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        g41 g41Var = this.b;
        float f3 = g41Var.h + f;
        g41Var.h = f3;
        float f4 = g41Var.n + f2;
        g41Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > an.e) {
            g41Var.r = true;
        }
        if (!g41Var.d) {
            return false;
        }
        float f5 = g41Var.f - f;
        g41Var.f = f5;
        u41 u41Var = this.a;
        u41Var.setTranslationX(f5);
        float f6 = g41Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !g41Var.w) && (i <= 0 || !g41Var.x))) {
            return true;
        }
        u41Var.setAlpha(1.0f - (Math.abs(f6) / u41Var.getWidth()));
        return true;
    }
}
