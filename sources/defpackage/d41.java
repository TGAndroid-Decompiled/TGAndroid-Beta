package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class d41 extends GestureDetector.SimpleOnGestureListener {
    public final t31 a;
    public final f31 b;

    public d41(f31 f31Var, t31 t31Var) {
        this.b = f31Var;
        this.a = t31Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        f31 f31Var = this.b;
        if (f31Var.s) {
            return false;
        }
        np4 np4Var = t31.IN_OUT_OFFSET_Y;
        t31 t31Var = this.a;
        f31Var.w = t31Var.c(true);
        f31Var.x = t31Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        f31 f31Var = this.b;
        if ((i < 0 && f31Var.w) || (f > 0.0f && f31Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        t31 t31Var = this.a;
        sza szaVar = new sza(t31Var, sza.o, signum * t31Var.getWidth() * 2.0f);
        if (!z) {
            szaVar.a(new fw3(this) {
                public final d41 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(sza szaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    d41 d41Var = this.b;
                    switch (b) {
                        case 0:
                            d41Var.b.H.b();
                            return;
                        default:
                            d41Var.b.H.b();
                            return;
                    }
                }
            });
            szaVar.b(new j30(t31Var, (byte) 2));
        }
        szaVar.m.a(1.0f);
        szaVar.m.b(100.0f);
        szaVar.a = f;
        szaVar.h();
        if (z) {
            sza szaVar2 = new sza((Object) t31Var, (np4) sza.v, 0.0f);
            szaVar2.a(new fw3(this) {
                public final d41 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(sza szaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    d41 d41Var = this.b;
                    switch (b) {
                        case 0:
                            d41Var.b.H.b();
                            return;
                        default:
                            d41Var.b.H.b();
                            return;
                    }
                }
            });
            szaVar2.b(new Object());
            szaVar.m.a(1.0f);
            szaVar.m.b(10.0f);
            szaVar.a = f;
            szaVar2.h();
        }
        f31Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f31 f31Var = this.b;
        float f3 = f31Var.h + f;
        f31Var.h = f3;
        float f4 = f31Var.n + f2;
        f31Var.n = f4;
        if (Utilities.u(0.0f, 0.0f, f3, f4) > nm.e) {
            f31Var.r = true;
        }
        if (!f31Var.d) {
            return false;
        }
        float f5 = f31Var.f - f;
        f31Var.f = f5;
        t31 t31Var = this.a;
        t31Var.setTranslationX(f5);
        float f6 = f31Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !f31Var.w) && (i <= 0 || !f31Var.x))) {
            return true;
        }
        t31Var.setAlpha(1.0f - (Math.abs(f6) / t31Var.getWidth()));
        return true;
    }
}
