package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class o31 extends GestureDetector.SimpleOnGestureListener {
    public final d31 a;
    public final p21 b;

    public o31(p21 p21Var, d31 d31Var) {
        this.b = p21Var;
        this.a = d31Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        p21 p21Var = this.b;
        if (p21Var.s) {
            return false;
        }
        yn4 yn4Var = d31.IN_OUT_OFFSET_Y;
        d31 d31Var = this.a;
        p21Var.w = d31Var.c(true);
        p21Var.x = d31Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        p21 p21Var = this.b;
        if ((i < 0 && p21Var.w) || (f > 0.0f && p21Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        d31 d31Var = this.a;
        jxa jxaVar = new jxa(d31Var, jxa.o, signum * d31Var.getWidth() * 2.0f);
        if (!z) {
            jxaVar.a(new xu3(this) {
                public final o31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(jxa jxaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    o31 o31Var = this.b;
                    switch (b) {
                        case 0:
                            o31Var.b.E.b();
                            return;
                        default:
                            o31Var.b.E.b();
                            return;
                    }
                }
            });
            jxaVar.b(new l20(d31Var, (byte) 2));
        }
        jxaVar.m.a(1.0f);
        jxaVar.m.b(100.0f);
        jxaVar.a = f;
        jxaVar.h();
        if (z) {
            jxa jxaVar2 = new jxa((Object) d31Var, (yn4) jxa.v, 0.0f);
            jxaVar2.a(new xu3(this) {
                public final o31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(jxa jxaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    o31 o31Var = this.b;
                    switch (b) {
                        case 0:
                            o31Var.b.E.b();
                            return;
                        default:
                            o31Var.b.E.b();
                            return;
                    }
                }
            });
            jxaVar2.b(new Object());
            jxaVar.m.a(1.0f);
            jxaVar.m.b(10.0f);
            jxaVar.a = f;
            jxaVar2.h();
        }
        p21Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        p21 p21Var = this.b;
        float f3 = p21Var.h + f;
        p21Var.h = f3;
        float f4 = p21Var.n + f2;
        p21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > ul.e) {
            p21Var.r = true;
        }
        if (!p21Var.d) {
            return false;
        }
        float f5 = p21Var.f - f;
        p21Var.f = f5;
        d31 d31Var = this.a;
        d31Var.setTranslationX(f5);
        float f6 = p21Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !p21Var.w) && (i <= 0 || !p21Var.x))) {
            return true;
        }
        d31Var.setAlpha(1.0f - (Math.abs(f6) / d31Var.getWidth()));
        return true;
    }
}
