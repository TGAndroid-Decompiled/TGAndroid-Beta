package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class t31 extends GestureDetector.SimpleOnGestureListener {
    public final i31 a;
    public final u21 b;

    public t31(u21 u21Var, i31 i31Var) {
        this.b = u21Var;
        this.a = i31Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        u21 u21Var = this.b;
        if (u21Var.s) {
            return false;
        }
        do4 do4Var = i31.IN_OUT_OFFSET_Y;
        i31 i31Var = this.a;
        u21Var.w = i31Var.c(true);
        u21Var.x = i31Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        u21 u21Var = this.b;
        if ((i < 0 && u21Var.w) || (f > 0.0f && u21Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        i31 i31Var = this.a;
        fya fyaVar = new fya(i31Var, fya.o, signum * i31Var.getWidth() * 2.0f);
        if (!z) {
            fyaVar.a(new bv3(this) {
                public final t31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(fya fyaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    t31 t31Var = this.b;
                    switch (b) {
                        case 0:
                            t31Var.b.E.b();
                            return;
                        default:
                            t31Var.b.E.b();
                            return;
                    }
                }
            });
            fyaVar.b(new q20(i31Var, (byte) 2));
        }
        fyaVar.m.a(1.0f);
        fyaVar.m.b(100.0f);
        fyaVar.a = f;
        fyaVar.h();
        if (z) {
            fya fyaVar2 = new fya((Object) i31Var, (do4) fya.v, 0.0f);
            fyaVar2.a(new bv3(this) {
                public final t31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(fya fyaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    t31 t31Var = this.b;
                    switch (b) {
                        case 0:
                            t31Var.b.E.b();
                            return;
                        default:
                            t31Var.b.E.b();
                            return;
                    }
                }
            });
            fyaVar2.b(new Object());
            fyaVar.m.a(1.0f);
            fyaVar.m.b(10.0f);
            fyaVar.a = f;
            fyaVar2.h();
        }
        u21Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        u21 u21Var = this.b;
        float f3 = u21Var.h + f;
        u21Var.h = f3;
        float f4 = u21Var.n + f2;
        u21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > bm.e) {
            u21Var.r = true;
        }
        if (!u21Var.d) {
            return false;
        }
        float f5 = u21Var.f - f;
        u21Var.f = f5;
        i31 i31Var = this.a;
        i31Var.setTranslationX(f5);
        float f6 = u21Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !u21Var.w) && (i <= 0 || !u21Var.x))) {
            return true;
        }
        i31Var.setAlpha(1.0f - (Math.abs(f6) / i31Var.getWidth()));
        return true;
    }
}
