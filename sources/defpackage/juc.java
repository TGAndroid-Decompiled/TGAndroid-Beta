package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class juc implements Runnable {
    public final byte a;
    public final yuc b;

    public juc(yuc yucVar, byte b) {
        this.a = b;
        this.b = yucVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        yuc yucVar = this.b;
        switch (b) {
            case 0:
                yucVar.u0.b();
                return;
            case 1:
                yucVar.u0.b();
                return;
            case 2:
                yucVar.u0.b();
                return;
            case 3:
                guc gucVar = yucVar.a0;
                gucVar.d0 = false;
                gucVar.invalidate();
                return;
            case 4:
                yucVar.u0.b();
                return;
            case 5:
                yucVar.q0 = yucVar.p0;
                yucVar.y();
                return;
            case 6:
                yucVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                yucVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                yucVar.e.getLocationOnScreen(iArr);
                yucVar.e.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                yucVar.e.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                yucVar.h.getLocationOnScreen(iArr);
                yucVar.h.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                yucVar.h.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                yucVar.f.getLocationOnScreen(iArr);
                yucVar.f.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                yucVar.f.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                yucVar.n.getLocationOnScreen(iArr);
                yucVar.n.setTranslationX((((yucVar.f0.getWidth() + i) - iArr[0]) - bm.M(49.0f)) - bm.M(60.0f));
                yucVar.n.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                yucVar.n.setAlpha(1.0f);
                yucVar.e.setAlpha(1.0f);
                yucVar.h.setAlpha(1.0f);
                yucVar.f.setAlpha(1.0f);
                yucVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                yucVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                yucVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                yucVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                yucVar.u0.b();
                return;
            case 9:
                int i3 = hoa.b1;
                if (i3 < 2) {
                    hoa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hoa.b1);
                    edit.apply();
                    yucVar.O0.setTranslationY(yucVar.O.getY() + bm.M(36.0f));
                    yucVar.O0.w();
                    return;
                }
                return;
            case 10:
                yucVar.u0.b();
                return;
            case 11:
                yucVar.u0.setAlpha(1.0f);
                yucVar.u0.invalidate();
                ValueAnimator a = yucVar.a(true);
                yucVar.I.setAlpha(0.0f);
                yucVar.J.setAlpha(0.0f);
                yucVar.O.setAlpha(0.0f);
                yucVar.Y.setAlpha(0.0f);
                yucVar.j0.setAlpha(0.0f);
                yucVar.h0.setAlpha(0.0f);
                yucVar.i0.setAlpha(0.0f);
                yucVar.L.setAlpha(0.0f);
                yucVar.M0.setAlpha(0.0f);
                yucVar.Z.c0 = true;
                bm.g3(new flc(yucVar, a, (byte) 27), 32L);
                return;
            case 12:
                yucVar.R0 = false;
                kxc kxcVar = yucVar.N0;
                if (kxcVar == null || !kxcVar.W) {
                    z = false;
                }
                if (yucVar.z0 && yucVar.x0 && !yucVar.C0 && !z) {
                    yucVar.K0 = System.currentTimeMillis();
                    yucVar.r(false);
                    yucVar.q0 = yucVar.p0;
                    yucVar.y();
                    return;
                }
                return;
            case 13:
                if (yucVar.p0 == 3) {
                    yucVar.E.b(true, false);
                    jxc jxcVar = yucVar.w;
                    if (!jxcVar.S) {
                        jxcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!yucVar.G0 && !yucVar.E0) {
                    yucVar.g();
                    return;
                }
                return;
        }
    }
}
