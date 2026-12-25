package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class r5d implements Runnable {
    public final byte a;
    public final h6d b;

    public r5d(h6d h6dVar, byte b) {
        this.a = b;
        this.b = h6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        h6d h6dVar = this.b;
        switch (b) {
            case 0:
                h6dVar.x0.b();
                return;
            case 1:
                h6dVar.x0.b();
                return;
            case 2:
                h6dVar.x0.b();
                return;
            case 3:
                o5d o5dVar = h6dVar.d0;
                o5dVar.g0 = false;
                o5dVar.invalidate();
                return;
            case 4:
                h6dVar.x0.b();
                return;
            case 5:
                h6dVar.t0 = h6dVar.s0;
                h6dVar.y();
                return;
            case 6:
                h6dVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                h6dVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                h6dVar.e.getLocationOnScreen(iArr);
                h6dVar.e.setTranslationX(cn.M(42.0f) + (i - iArr[0]));
                h6dVar.e.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                h6dVar.h.getLocationOnScreen(iArr);
                h6dVar.h.setTranslationX(cn.M(42.0f) + (i - iArr[0]));
                h6dVar.h.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                h6dVar.f.getLocationOnScreen(iArr);
                h6dVar.f.setTranslationX(cn.M(42.0f) + (i - iArr[0]));
                h6dVar.f.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                h6dVar.n.getLocationOnScreen(iArr);
                h6dVar.n.setTranslationX((((h6dVar.i0.getWidth() + i) - iArr[0]) - cn.M(49.0f)) - cn.M(60.0f));
                h6dVar.n.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                h6dVar.n.setAlpha(1.0f);
                h6dVar.e.setAlpha(1.0f);
                h6dVar.h.setAlpha(1.0f);
                h6dVar.f.setAlpha(1.0f);
                h6dVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                h6dVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                h6dVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                h6dVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                h6dVar.x0.b();
                return;
            case 9:
                int i3 = xwa.b1;
                if (i3 < 2) {
                    xwa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", xwa.b1);
                    edit.apply();
                    h6dVar.R0.setTranslationY(h6dVar.R.getY() + cn.M(36.0f));
                    h6dVar.R0.y();
                    return;
                }
                return;
            case 10:
                h6dVar.x0.b();
                return;
            case 11:
                h6dVar.x0.setAlpha(1.0f);
                h6dVar.x0.invalidate();
                ValueAnimator a = h6dVar.a(true);
                h6dVar.L.setAlpha(0.0f);
                h6dVar.M.setAlpha(0.0f);
                h6dVar.R.setAlpha(0.0f);
                h6dVar.b0.setAlpha(0.0f);
                h6dVar.m0.setAlpha(0.0f);
                h6dVar.k0.setAlpha(0.0f);
                h6dVar.l0.setAlpha(0.0f);
                h6dVar.O.setAlpha(0.0f);
                h6dVar.P0.setAlpha(0.0f);
                h6dVar.c0.f0 = true;
                cn.h3(new yvc(h6dVar, a, (byte) 26), 32L);
                return;
            case 12:
                h6dVar.U0 = false;
                v8d v8dVar = h6dVar.Q0;
                if (v8dVar == null || !v8dVar.c0) {
                    z = false;
                }
                if (h6dVar.C0 && h6dVar.A0 && !h6dVar.F0 && !z) {
                    h6dVar.N0 = System.currentTimeMillis();
                    h6dVar.r(false);
                    h6dVar.t0 = h6dVar.s0;
                    h6dVar.y();
                    return;
                }
                return;
            case 13:
                if (h6dVar.s0 == 3) {
                    h6dVar.H.b(true, false);
                    u8d u8dVar = h6dVar.w;
                    if (!u8dVar.V) {
                        u8dVar.V = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!h6dVar.J0 && !h6dVar.H0) {
                    h6dVar.g();
                    return;
                }
                return;
        }
    }
}
