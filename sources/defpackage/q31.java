package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class q31 extends GestureDetector.SimpleOnGestureListener {
    public final f31 a;
    public final r21 b;

    public q31(r21 r21Var, f31 f31Var) {
        this.b = r21Var;
        this.a = f31Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        r21 r21Var = this.b;
        if (r21Var.s) {
            return false;
        }
        ro4 ro4Var = f31.IN_OUT_OFFSET_Y;
        f31 f31Var = this.a;
        r21Var.w = f31Var.c(true);
        r21Var.x = f31Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        r21 r21Var = this.b;
        if ((i < 0 && r21Var.w) || (f > 0.0f && r21Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        f31 f31Var = this.a;
        l1b l1bVar = new l1b(f31Var, l1b.o, signum * f31Var.getWidth() * 2.0f);
        if (!z) {
            l1bVar.a(new rv3(this) {
                public final q31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(l1b l1bVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    q31 q31Var = this.b;
                    switch (b) {
                        case 0:
                            q31Var.b.E.b();
                            return;
                        default:
                            q31Var.b.E.b();
                            return;
                    }
                }
            });
            l1bVar.b(new p20(f31Var, (byte) 2));
        }
        l1bVar.m.a(1.0f);
        l1bVar.m.b(100.0f);
        l1bVar.a = f;
        l1bVar.h();
        if (z) {
            l1b l1bVar2 = new l1b((Object) f31Var, (ro4) l1b.v, 0.0f);
            l1bVar2.a(new rv3(this) {
                public final q31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(l1b l1bVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    q31 q31Var = this.b;
                    switch (b) {
                        case 0:
                            q31Var.b.E.b();
                            return;
                        default:
                            q31Var.b.E.b();
                            return;
                    }
                }
            });
            l1bVar2.b(new Object());
            l1bVar.m.a(1.0f);
            l1bVar.m.b(10.0f);
            l1bVar.a = f;
            l1bVar2.h();
        }
        r21Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        r21 r21Var = this.b;
        float f3 = r21Var.h + f;
        r21Var.h = f3;
        float f4 = r21Var.n + f2;
        r21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > bm.e) {
            r21Var.r = true;
        }
        if (!r21Var.d) {
            return false;
        }
        float f5 = r21Var.f - f;
        r21Var.f = f5;
        f31 f31Var = this.a;
        f31Var.setTranslationX(f5);
        float f6 = r21Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !r21Var.w) && (i <= 0 || !r21Var.x))) {
            return true;
        }
        f31Var.setAlpha(1.0f - (Math.abs(f6) / f31Var.getWidth()));
        return true;
    }
}
