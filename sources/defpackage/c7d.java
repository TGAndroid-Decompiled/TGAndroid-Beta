package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class c7d implements Runnable {
    public final byte a;
    public final r7d b;

    public c7d(r7d r7dVar, byte b) {
        this.a = b;
        this.b = r7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        r7d r7dVar = this.b;
        switch (b) {
            case 0:
                r7dVar.x0.b();
                return;
            case 1:
                r7dVar.x0.b();
                return;
            case 2:
                r7dVar.x0.b();
                return;
            case 3:
                z6d z6dVar = r7dVar.d0;
                z6dVar.g0 = false;
                z6dVar.invalidate();
                return;
            case 4:
                r7dVar.x0.b();
                return;
            case 5:
                r7dVar.t0 = r7dVar.s0;
                r7dVar.y();
                return;
            case 6:
                r7dVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                r7dVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                r7dVar.e.getLocationOnScreen(iArr);
                r7dVar.e.setTranslationX(cn.M(42.0f) + (i - iArr[0]));
                r7dVar.e.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                r7dVar.h.getLocationOnScreen(iArr);
                r7dVar.h.setTranslationX(cn.M(42.0f) + (i - iArr[0]));
                r7dVar.h.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                r7dVar.f.getLocationOnScreen(iArr);
                r7dVar.f.setTranslationX(cn.M(42.0f) + (i - iArr[0]));
                r7dVar.f.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                r7dVar.n.getLocationOnScreen(iArr);
                r7dVar.n.setTranslationX((((r7dVar.i0.getWidth() + i) - iArr[0]) - cn.M(49.0f)) - cn.M(60.0f));
                r7dVar.n.setTranslationY(cn.M(44.0f) + (i2 - iArr[1]));
                r7dVar.n.setAlpha(1.0f);
                r7dVar.e.setAlpha(1.0f);
                r7dVar.h.setAlpha(1.0f);
                r7dVar.f.setAlpha(1.0f);
                r7dVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                r7dVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                r7dVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                r7dVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                r7dVar.x0.b();
                return;
            case 9:
                int i3 = yxa.b1;
                if (i3 < 2) {
                    yxa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", yxa.b1);
                    edit.apply();
                    r7dVar.R0.setTranslationY(r7dVar.R.getY() + cn.M(36.0f));
                    r7dVar.R0.y();
                    return;
                }
                return;
            case 10:
                r7dVar.x0.b();
                return;
            case 11:
                r7dVar.x0.setAlpha(1.0f);
                r7dVar.x0.invalidate();
                ValueAnimator a = r7dVar.a(true);
                r7dVar.L.setAlpha(0.0f);
                r7dVar.M.setAlpha(0.0f);
                r7dVar.R.setAlpha(0.0f);
                r7dVar.b0.setAlpha(0.0f);
                r7dVar.m0.setAlpha(0.0f);
                r7dVar.k0.setAlpha(0.0f);
                r7dVar.l0.setAlpha(0.0f);
                r7dVar.O.setAlpha(0.0f);
                r7dVar.P0.setAlpha(0.0f);
                r7dVar.c0.f0 = true;
                cn.h3(new fxc(r7dVar, a, (byte) 29), 32L);
                return;
            case 12:
                r7dVar.U0 = false;
                had hadVar = r7dVar.Q0;
                if (hadVar == null || !hadVar.c0) {
                    z = false;
                }
                if (r7dVar.C0 && r7dVar.A0 && !r7dVar.F0 && !z) {
                    r7dVar.N0 = System.currentTimeMillis();
                    r7dVar.r(false);
                    r7dVar.t0 = r7dVar.s0;
                    r7dVar.y();
                    return;
                }
                return;
            case 13:
                if (r7dVar.s0 == 3) {
                    r7dVar.H.b(true, false);
                    gad gadVar = r7dVar.w;
                    if (!gadVar.V) {
                        gadVar.V = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!r7dVar.J0 && !r7dVar.H0) {
                    r7dVar.g();
                    return;
                }
                return;
        }
    }
}
