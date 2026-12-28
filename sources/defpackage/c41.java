package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class c41 extends GestureDetector.SimpleOnGestureListener {
    public final s31 a;
    public final e31 b;

    public c41(e31 e31Var, s31 s31Var) {
        this.b = e31Var;
        this.a = s31Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        e31 e31Var = this.b;
        if (e31Var.s) {
            return false;
        }
        mp4 mp4Var = s31.IN_OUT_OFFSET_Y;
        s31 s31Var = this.a;
        e31Var.w = s31Var.c(true);
        e31Var.x = s31Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        e31 e31Var = this.b;
        if ((i < 0 && e31Var.w) || (f > 0.0f && e31Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        s31 s31Var = this.a;
        xxa xxaVar = new xxa(s31Var, xxa.o, signum * s31Var.getWidth() * 2.0f);
        if (!z) {
            xxaVar.a(new ew3(this) {
                public final c41 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(xxa xxaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    c41 c41Var = this.b;
                    switch (b) {
                        case 0:
                            c41Var.b.H.b();
                            return;
                        default:
                            c41Var.b.H.b();
                            return;
                    }
                }
            });
            xxaVar.b(new j30(s31Var, (byte) 2));
        }
        xxaVar.m.a(1.0f);
        xxaVar.m.b(100.0f);
        xxaVar.a = f;
        xxaVar.h();
        if (z) {
            xxa xxaVar2 = new xxa((Object) s31Var, (mp4) xxa.v, 0.0f);
            xxaVar2.a(new ew3(this) {
                public final c41 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(xxa xxaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    c41 c41Var = this.b;
                    switch (b) {
                        case 0:
                            c41Var.b.H.b();
                            return;
                        default:
                            c41Var.b.H.b();
                            return;
                    }
                }
            });
            xxaVar2.b(new Object());
            xxaVar.m.a(1.0f);
            xxaVar.m.b(10.0f);
            xxaVar.a = f;
            xxaVar2.h();
        }
        e31Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        e31 e31Var = this.b;
        float f3 = e31Var.h + f;
        e31Var.h = f3;
        float f4 = e31Var.n + f2;
        e31Var.n = f4;
        if (Utilities.u(0.0f, 0.0f, f3, f4) > nm.e) {
            e31Var.r = true;
        }
        if (!e31Var.d) {
            return false;
        }
        float f5 = e31Var.f - f;
        e31Var.f = f5;
        s31 s31Var = this.a;
        s31Var.setTranslationX(f5);
        float f6 = e31Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !e31Var.w) && (i <= 0 || !e31Var.x))) {
            return true;
        }
        s31Var.setAlpha(1.0f - (Math.abs(f6) / s31Var.getWidth()));
        return true;
    }
}
