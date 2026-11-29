package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class k31 extends GestureDetector.SimpleOnGestureListener {
    public final z21 a;
    public final l21 b;

    public k31(l21 l21Var, z21 z21Var) {
        this.b = l21Var;
        this.a = z21Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        l21 l21Var = this.b;
        if (l21Var.s) {
            return false;
        }
        zl4 zl4Var = z21.IN_OUT_OFFSET_Y;
        z21 z21Var = this.a;
        l21Var.w = z21Var.c(true);
        l21Var.x = z21Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        l21 l21Var = this.b;
        if ((i < 0 && l21Var.w) || (f > 0.0f && l21Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        z21 z21Var = this.a;
        qsa qsaVar = new qsa(z21Var, qsa.o, signum * z21Var.getWidth() * 2.0f);
        if (!z) {
            qsaVar.a(new yt3(this) {
                public final k31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(qsa qsaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    k31 k31Var = this.b;
                    switch (b) {
                        case 0:
                            k31Var.b.E.b();
                            return;
                        default:
                            k31Var.b.E.b();
                            return;
                    }
                }
            });
            qsaVar.b(new h20(z21Var, (byte) 2));
        }
        qsaVar.m.a(1.0f);
        qsaVar.m.b(100.0f);
        qsaVar.a = f;
        qsaVar.h();
        if (z) {
            qsa qsaVar2 = new qsa((Object) z21Var, (zl4) qsa.v, 0.0f);
            qsaVar2.a(new yt3(this) {
                public final k31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(qsa qsaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    k31 k31Var = this.b;
                    switch (b) {
                        case 0:
                            k31Var.b.E.b();
                            return;
                        default:
                            k31Var.b.E.b();
                            return;
                    }
                }
            });
            qsaVar2.b(new Object());
            qsaVar.m.a(1.0f);
            qsaVar.m.b(10.0f);
            qsaVar.a = f;
            qsaVar2.h();
        }
        l21Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        l21 l21Var = this.b;
        float f3 = l21Var.h + f;
        l21Var.h = f3;
        float f4 = l21Var.n + f2;
        l21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > hm.e) {
            l21Var.r = true;
        }
        if (!l21Var.d) {
            return false;
        }
        float f5 = l21Var.f - f;
        l21Var.f = f5;
        z21 z21Var = this.a;
        z21Var.setTranslationX(f5);
        float f6 = l21Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !l21Var.w) && (i <= 0 || !l21Var.x))) {
            return true;
        }
        z21Var.setAlpha(1.0f - (Math.abs(f6) / z21Var.getWidth()));
        return true;
    }
}
