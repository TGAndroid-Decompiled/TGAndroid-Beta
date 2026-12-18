package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class l41 extends GestureDetector.SimpleOnGestureListener {
    public final a41 a;
    public final m31 b;

    public l41(m31 m31Var, a41 a41Var) {
        this.b = m31Var;
        this.a = a41Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        m31 m31Var = this.b;
        if (m31Var.s) {
            return false;
        }
        ls4 ls4Var = a41.IN_OUT_OFFSET_Y;
        a41 a41Var = this.a;
        m31Var.w = a41Var.c(true);
        m31Var.x = a41Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        m31 m31Var = this.b;
        if ((i < 0 && m31Var.w) || (f > 0.0f && m31Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        a41 a41Var = this.a;
        j7b j7bVar = new j7b(a41Var, j7b.o, signum * a41Var.getWidth() * 2.0f);
        if (!z) {
            j7bVar.a(new dy3(this) {
                public final l41 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(j7b j7bVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    l41 l41Var = this.b;
                    switch (b) {
                        case 0:
                            l41Var.b.H.b();
                            return;
                        default:
                            l41Var.b.H.b();
                            return;
                    }
                }
            });
            j7bVar.b(new z20(a41Var, (byte) 2));
        }
        j7bVar.m.a(1.0f);
        j7bVar.m.b(100.0f);
        j7bVar.a = f;
        j7bVar.h();
        if (z) {
            j7b j7bVar2 = new j7b((Object) a41Var, (ls4) j7b.v, 0.0f);
            j7bVar2.a(new dy3(this) {
                public final l41 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(j7b j7bVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    l41 l41Var = this.b;
                    switch (b) {
                        case 0:
                            l41Var.b.H.b();
                            return;
                        default:
                            l41Var.b.H.b();
                            return;
                    }
                }
            });
            j7bVar2.b(new Object());
            j7bVar.m.a(1.0f);
            j7bVar.m.b(10.0f);
            j7bVar.a = f;
            j7bVar2.h();
        }
        m31Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m31 m31Var = this.b;
        float f3 = m31Var.h + f;
        m31Var.h = f3;
        float f4 = m31Var.n + f2;
        m31Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > cm.e) {
            m31Var.r = true;
        }
        if (!m31Var.d) {
            return false;
        }
        float f5 = m31Var.f - f;
        m31Var.f = f5;
        a41 a41Var = this.a;
        a41Var.setTranslationX(f5);
        float f6 = m31Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !m31Var.w) && (i <= 0 || !m31Var.x))) {
            return true;
        }
        a41Var.setAlpha(1.0f - (Math.abs(f6) / a41Var.getWidth()));
        return true;
    }
}
