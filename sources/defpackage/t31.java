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
        so4 so4Var = i31.IN_OUT_OFFSET_Y;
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
        mza mzaVar = new mza(i31Var, mza.o, signum * i31Var.getWidth() * 2.0f);
        if (!z) {
            mzaVar.a(new pv3(this) {
                public final t31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(mza mzaVar2, boolean z2, float f3, float f4) {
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
            mzaVar.b(new p20(i31Var, (byte) 2));
        }
        mzaVar.m.a(1.0f);
        mzaVar.m.b(100.0f);
        mzaVar.a = f;
        mzaVar.h();
        if (z) {
            mza mzaVar2 = new mza((Object) i31Var, (so4) mza.v, 0.0f);
            mzaVar2.a(new pv3(this) {
                public final t31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(mza mzaVar22, boolean z2, float f3, float f4) {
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
            mzaVar2.b(new Object());
            mzaVar.m.a(1.0f);
            mzaVar.m.b(10.0f);
            mzaVar.a = f;
            mzaVar2.h();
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
