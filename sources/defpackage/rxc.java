package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class rxc implements Runnable {
    public final byte a;
    public final hyc b;

    public rxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                hycVar.u0.b();
                return;
            case 1:
                hycVar.u0.b();
                return;
            case 2:
                hycVar.u0.b();
                return;
            case 3:
                oxc oxcVar = hycVar.a0;
                oxcVar.d0 = false;
                oxcVar.invalidate();
                return;
            case 4:
                hycVar.u0.b();
                return;
            case 5:
                hycVar.q0 = hycVar.p0;
                hycVar.y();
                return;
            case 6:
                hycVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                hycVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                hycVar.e.getLocationOnScreen(iArr);
                hycVar.e.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                hycVar.e.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                hycVar.h.getLocationOnScreen(iArr);
                hycVar.h.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                hycVar.h.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                hycVar.f.getLocationOnScreen(iArr);
                hycVar.f.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                hycVar.f.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                hycVar.n.getLocationOnScreen(iArr);
                hycVar.n.setTranslationX((((hycVar.f0.getWidth() + i) - iArr[0]) - bm.M(49.0f)) - bm.M(60.0f));
                hycVar.n.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                hycVar.n.setAlpha(1.0f);
                hycVar.e.setAlpha(1.0f);
                hycVar.h.setAlpha(1.0f);
                hycVar.f.setAlpha(1.0f);
                hycVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                hycVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                hycVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                hycVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                hycVar.u0.b();
                return;
            case 9:
                int i3 = hqa.c1;
                if (i3 < 2) {
                    hqa.c1 = i3 + 1;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hqa.c1);
                    edit.apply();
                    hycVar.O0.setTranslationY(hycVar.O.getY() + bm.M(36.0f));
                    hycVar.O0.x();
                    return;
                }
                return;
            case 10:
                hycVar.u0.b();
                return;
            case 11:
                hycVar.u0.setAlpha(1.0f);
                hycVar.u0.invalidate();
                ValueAnimator a = hycVar.a(true);
                hycVar.I.setAlpha(0.0f);
                hycVar.J.setAlpha(0.0f);
                hycVar.O.setAlpha(0.0f);
                hycVar.Y.setAlpha(0.0f);
                hycVar.j0.setAlpha(0.0f);
                hycVar.h0.setAlpha(0.0f);
                hycVar.i0.setAlpha(0.0f);
                hycVar.L.setAlpha(0.0f);
                hycVar.M0.setAlpha(0.0f);
                hycVar.Z.c0 = true;
                bm.h3(new dtc(hycVar, a, (byte) 13), 32L);
                return;
            case 12:
                hycVar.R0 = false;
                t0d t0dVar = hycVar.N0;
                if (t0dVar == null || !t0dVar.W) {
                    z = false;
                }
                if (hycVar.z0 && hycVar.x0 && !hycVar.C0 && !z) {
                    hycVar.K0 = System.currentTimeMillis();
                    hycVar.r(false);
                    hycVar.q0 = hycVar.p0;
                    hycVar.y();
                    return;
                }
                return;
            case 13:
                if (hycVar.p0 == 3) {
                    hycVar.E.b(true, false);
                    s0d s0dVar = hycVar.w;
                    if (!s0dVar.S) {
                        s0dVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!hycVar.G0 && !hycVar.E0) {
                    hycVar.g();
                    return;
                }
                return;
        }
    }
}
