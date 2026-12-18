package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class t4d implements Runnable {
    public final byte a;
    public final i5d b;

    public t4d(i5d i5dVar, byte b) {
        this.a = b;
        this.b = i5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        i5d i5dVar = this.b;
        switch (b) {
            case 0:
                i5dVar.x0.b();
                return;
            case 1:
                i5dVar.x0.b();
                return;
            case 2:
                i5dVar.x0.b();
                return;
            case 3:
                q4d q4dVar = i5dVar.d0;
                q4dVar.g0 = false;
                q4dVar.invalidate();
                return;
            case 4:
                i5dVar.x0.b();
                return;
            case 5:
                i5dVar.t0 = i5dVar.s0;
                i5dVar.y();
                return;
            case 6:
                i5dVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                i5dVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                i5dVar.e.getLocationOnScreen(iArr);
                i5dVar.e.setTranslationX(cm.M(42.0f) + (i - iArr[0]));
                i5dVar.e.setTranslationY(cm.M(44.0f) + (i2 - iArr[1]));
                i5dVar.h.getLocationOnScreen(iArr);
                i5dVar.h.setTranslationX(cm.M(42.0f) + (i - iArr[0]));
                i5dVar.h.setTranslationY(cm.M(44.0f) + (i2 - iArr[1]));
                i5dVar.f.getLocationOnScreen(iArr);
                i5dVar.f.setTranslationX(cm.M(42.0f) + (i - iArr[0]));
                i5dVar.f.setTranslationY(cm.M(44.0f) + (i2 - iArr[1]));
                i5dVar.n.getLocationOnScreen(iArr);
                i5dVar.n.setTranslationX((((i5dVar.i0.getWidth() + i) - iArr[0]) - cm.M(49.0f)) - cm.M(60.0f));
                i5dVar.n.setTranslationY(cm.M(44.0f) + (i2 - iArr[1]));
                i5dVar.n.setAlpha(1.0f);
                i5dVar.e.setAlpha(1.0f);
                i5dVar.h.setAlpha(1.0f);
                i5dVar.f.setAlpha(1.0f);
                i5dVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                i5dVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                i5dVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                i5dVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                i5dVar.x0.b();
                return;
            case 9:
                int i3 = hwa.b1;
                if (i3 < 2) {
                    hwa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hwa.b1);
                    edit.apply();
                    i5dVar.R0.setTranslationY(i5dVar.R.getY() + cm.M(36.0f));
                    i5dVar.R0.x();
                    return;
                }
                return;
            case 10:
                i5dVar.x0.b();
                return;
            case 11:
                i5dVar.x0.setAlpha(1.0f);
                i5dVar.x0.invalidate();
                ValueAnimator a = i5dVar.a(true);
                i5dVar.L.setAlpha(0.0f);
                i5dVar.M.setAlpha(0.0f);
                i5dVar.R.setAlpha(0.0f);
                i5dVar.b0.setAlpha(0.0f);
                i5dVar.m0.setAlpha(0.0f);
                i5dVar.k0.setAlpha(0.0f);
                i5dVar.l0.setAlpha(0.0f);
                i5dVar.O.setAlpha(0.0f);
                i5dVar.P0.setAlpha(0.0f);
                i5dVar.c0.f0 = true;
                cm.g3(new gyc(i5dVar, a, (byte) 18), 32L);
                return;
            case 12:
                i5dVar.U0 = false;
                v7d v7dVar = i5dVar.Q0;
                if (v7dVar == null || !v7dVar.c0) {
                    z = false;
                }
                if (i5dVar.C0 && i5dVar.A0 && !i5dVar.F0 && !z) {
                    i5dVar.N0 = System.currentTimeMillis();
                    i5dVar.r(false);
                    i5dVar.t0 = i5dVar.s0;
                    i5dVar.y();
                    return;
                }
                return;
            case 13:
                if (i5dVar.s0 == 3) {
                    i5dVar.H.b(true, false);
                    u7d u7dVar = i5dVar.w;
                    if (!u7dVar.V) {
                        u7dVar.V = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!i5dVar.J0 && !i5dVar.H0) {
                    i5dVar.g();
                    return;
                }
                return;
        }
    }
}
