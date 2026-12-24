package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class l51 extends GestureDetector.SimpleOnGestureListener {
    public final a51 a;
    public final m41 b;

    public l51(m41 m41Var, a51 a51Var) {
        this.b = m41Var;
        this.a = a51Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        m41 m41Var = this.b;
        if (m41Var.s) {
            return false;
        }
        rt4 rt4Var = a51.IN_OUT_OFFSET_Y;
        a51 a51Var = this.a;
        m41Var.w = a51Var.c(true);
        m41Var.x = a51Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        m41 m41Var = this.b;
        if ((i < 0 && m41Var.w) || (f > 0.0f && m41Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        a51 a51Var = this.a;
        g9b g9bVar = new g9b(a51Var, g9b.o, signum * a51Var.getWidth() * 2.0f);
        if (!z) {
            g9bVar.a(new lz3(this) {
                public final l51 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(g9b g9bVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    l51 l51Var = this.b;
                    switch (b) {
                        case 0:
                            l51Var.b.H.b();
                            return;
                        default:
                            l51Var.b.H.b();
                            return;
                    }
                }
            });
            g9bVar.b(new a40(a51Var, (byte) 2));
        }
        g9bVar.m.a(1.0f);
        g9bVar.m.b(100.0f);
        g9bVar.a = f;
        g9bVar.h();
        if (z) {
            g9b g9bVar2 = new g9b((Object) a51Var, (rt4) g9b.v, 0.0f);
            g9bVar2.a(new lz3(this) {
                public final l51 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(g9b g9bVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    l51 l51Var = this.b;
                    switch (b) {
                        case 0:
                            l51Var.b.H.b();
                            return;
                        default:
                            l51Var.b.H.b();
                            return;
                    }
                }
            });
            g9bVar2.b(new Object());
            g9bVar.m.a(1.0f);
            g9bVar.m.b(10.0f);
            g9bVar.a = f;
            g9bVar2.h();
        }
        m41Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m41 m41Var = this.b;
        float f3 = m41Var.h + f;
        m41Var.h = f3;
        float f4 = m41Var.n + f2;
        m41Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > cn.e) {
            m41Var.r = true;
        }
        if (!m41Var.d) {
            return false;
        }
        float f5 = m41Var.f - f;
        m41Var.f = f5;
        a51 a51Var = this.a;
        a51Var.setTranslationX(f5);
        float f6 = m41Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !m41Var.w) && (i <= 0 || !m41Var.x))) {
            return true;
        }
        a51Var.setAlpha(1.0f - (Math.abs(f6) / a51Var.getWidth()));
        return true;
    }
}
