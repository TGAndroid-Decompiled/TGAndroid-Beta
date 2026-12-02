package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class i31 extends GestureDetector.SimpleOnGestureListener {
    public final x21 a;
    public final j21 b;

    public i31(j21 j21Var, x21 x21Var) {
        this.b = j21Var;
        this.a = x21Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        j21 j21Var = this.b;
        if (j21Var.s) {
            return false;
        }
        nn4 nn4Var = x21.IN_OUT_OFFSET_Y;
        x21 x21Var = this.a;
        j21Var.w = x21Var.c(true);
        j21Var.x = x21Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        j21 j21Var = this.b;
        if ((i < 0 && j21Var.w) || (f > 0.0f && j21Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        x21 x21Var = this.a;
        nva nvaVar = new nva(x21Var, nva.o, signum * x21Var.getWidth() * 2.0f);
        if (!z) {
            nvaVar.a(new ru3(this) {
                public final i31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(nva nvaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    i31 i31Var = this.b;
                    switch (b) {
                        case 0:
                            i31Var.b.E.b();
                            return;
                        default:
                            i31Var.b.E.b();
                            return;
                    }
                }
            });
            nvaVar.b(new f20(x21Var, (byte) 2));
        }
        nvaVar.m.a(1.0f);
        nvaVar.m.b(100.0f);
        nvaVar.a = f;
        nvaVar.h();
        if (z) {
            nva nvaVar2 = new nva((Object) x21Var, (nn4) nva.v, 0.0f);
            nvaVar2.a(new ru3(this) {
                public final i31 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(nva nvaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    i31 i31Var = this.b;
                    switch (b) {
                        case 0:
                            i31Var.b.E.b();
                            return;
                        default:
                            i31Var.b.E.b();
                            return;
                    }
                }
            });
            nvaVar2.b(new Object());
            nvaVar.m.a(1.0f);
            nvaVar.m.b(10.0f);
            nvaVar.a = f;
            nvaVar2.h();
        }
        j21Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        j21 j21Var = this.b;
        float f3 = j21Var.h + f;
        j21Var.h = f3;
        float f4 = j21Var.n + f2;
        j21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > ol.e) {
            j21Var.r = true;
        }
        if (!j21Var.d) {
            return false;
        }
        float f5 = j21Var.f - f;
        j21Var.f = f5;
        x21 x21Var = this.a;
        x21Var.setTranslationX(f5);
        float f6 = j21Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !j21Var.w) && (i <= 0 || !j21Var.x))) {
            return true;
        }
        x21Var.setAlpha(1.0f - (Math.abs(f6) / x21Var.getWidth()));
        return true;
    }
}
