package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class l21 extends GestureDetector.SimpleOnGestureListener {
    public final a21 a;
    public final m11 b;

    public l21(m11 m11Var, a21 a21Var) {
        this.b = m11Var;
        this.a = a21Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        m11 m11Var = this.b;
        if (m11Var.s) {
            return false;
        }
        wl4 wl4Var = a21.IN_OUT_OFFSET_Y;
        a21 a21Var = this.a;
        m11Var.w = a21Var.c(true);
        m11Var.x = a21Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        m11 m11Var = this.b;
        if ((i < 0 && m11Var.w) || (f > 0.0f && m11Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        a21 a21Var = this.a;
        pta ptaVar = new pta(a21Var, pta.o, signum * a21Var.getWidth() * 2.0f);
        if (!z) {
            ptaVar.a(new dt3(this) {
                public final l21 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(pta ptaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    l21 l21Var = this.b;
                    switch (b) {
                        case 0:
                            l21Var.b.E.b();
                            return;
                        default:
                            l21Var.b.E.b();
                            return;
                    }
                }
            });
            ptaVar.b(new h10(a21Var, (byte) 2));
        }
        ptaVar.m.a(1.0f);
        ptaVar.m.b(100.0f);
        ptaVar.a = f;
        ptaVar.h();
        if (z) {
            pta ptaVar2 = new pta((Object) a21Var, (wl4) pta.v, 0.0f);
            ptaVar2.a(new dt3(this) {
                public final l21 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(pta ptaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    l21 l21Var = this.b;
                    switch (b) {
                        case 0:
                            l21Var.b.E.b();
                            return;
                        default:
                            l21Var.b.E.b();
                            return;
                    }
                }
            });
            ptaVar2.b(new Object());
            ptaVar.m.a(1.0f);
            ptaVar.m.b(10.0f);
            ptaVar.a = f;
            ptaVar2.h();
        }
        m11Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m11 m11Var = this.b;
        float f3 = m11Var.h + f;
        m11Var.h = f3;
        float f4 = m11Var.n + f2;
        m11Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > hl.e) {
            m11Var.r = true;
        }
        if (!m11Var.d) {
            return false;
        }
        float f5 = m11Var.f - f;
        m11Var.f = f5;
        a21 a21Var = this.a;
        a21Var.setTranslationX(f5);
        float f6 = m11Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !m11Var.w) && (i <= 0 || !m11Var.x))) {
            return true;
        }
        a21Var.setAlpha(1.0f - (Math.abs(f6) / a21Var.getWidth()));
        return true;
    }
}
