package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class vkf implements Runnable {
    public final byte a;
    public final jlf b;

    public vkf(jlf jlfVar, byte b) {
        this.a = b;
        this.b = jlfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        jlf jlfVar = this.b;
        switch (b) {
            case 0:
                jlfVar.x0.b();
                return;
            case 1:
                jlfVar.x0.b();
                return;
            case 2:
                jlfVar.x0.b();
                return;
            case 3:
                skf skfVar = jlfVar.d0;
                skfVar.g0 = false;
                skfVar.invalidate();
                return;
            case 4:
                jlfVar.x0.b();
                return;
            case 5:
                jlfVar.t0 = jlfVar.s0;
                jlfVar.y();
                return;
            case 6:
                jlfVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                jlfVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                jlfVar.e.getLocationOnScreen(iArr);
                jlfVar.e.setTranslationX(nm.M(42.0f) + (i - iArr[0]));
                jlfVar.e.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                jlfVar.h.getLocationOnScreen(iArr);
                jlfVar.h.setTranslationX(nm.M(42.0f) + (i - iArr[0]));
                jlfVar.h.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                jlfVar.f.getLocationOnScreen(iArr);
                jlfVar.f.setTranslationX(nm.M(42.0f) + (i - iArr[0]));
                jlfVar.f.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                jlfVar.n.getLocationOnScreen(iArr);
                jlfVar.n.setTranslationX((((jlfVar.i0.getWidth() + i) - iArr[0]) - nm.M(49.0f)) - nm.M(60.0f));
                jlfVar.n.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                jlfVar.n.setAlpha(1.0f);
                jlfVar.e.setAlpha(1.0f);
                jlfVar.h.setAlpha(1.0f);
                jlfVar.f.setAlpha(1.0f);
                jlfVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                jlfVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                jlfVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                jlfVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                jlfVar.x0.b();
                return;
            case 9:
                int i3 = apa.b1;
                if (i3 < 2) {
                    apa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", apa.b1);
                    edit.apply();
                    jlfVar.R0.setTranslationY(jlfVar.R.getY() + nm.M(36.0f));
                    jlfVar.R0.y();
                    return;
                }
                return;
            case 10:
                jlfVar.x0.b();
                return;
            case 11:
                jlfVar.x0.setAlpha(1.0f);
                jlfVar.x0.invalidate();
                ValueAnimator a = jlfVar.a(true);
                jlfVar.L.setAlpha(0.0f);
                jlfVar.M.setAlpha(0.0f);
                jlfVar.R.setAlpha(0.0f);
                jlfVar.b0.setAlpha(0.0f);
                jlfVar.m0.setAlpha(0.0f);
                jlfVar.k0.setAlpha(0.0f);
                jlfVar.l0.setAlpha(0.0f);
                jlfVar.O.setAlpha(0.0f);
                jlfVar.P0.setAlpha(0.0f);
                jlfVar.c0.f0 = true;
                nm.i3(new lkf(jlfVar, a, (byte) 2), 32L);
                return;
            case 12:
                jlfVar.U0 = false;
                unf unfVar = jlfVar.Q0;
                if (unfVar == null || !unfVar.c0) {
                    z = false;
                }
                if (jlfVar.C0 && jlfVar.A0 && !jlfVar.F0 && !z) {
                    jlfVar.N0 = System.currentTimeMillis();
                    jlfVar.r(false);
                    jlfVar.t0 = jlfVar.s0;
                    jlfVar.y();
                    return;
                }
                return;
            case 13:
                if (jlfVar.s0 == 3) {
                    jlfVar.H.b(true, false);
                    tnf tnfVar = jlfVar.w;
                    if (!tnfVar.V) {
                        tnfVar.V = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!jlfVar.J0 && !jlfVar.H0) {
                    jlfVar.g();
                    return;
                }
                return;
        }
    }
}
