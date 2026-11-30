package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class pmc implements Runnable {
    public final byte a;
    public final enc b;

    public pmc(enc encVar, byte b) {
        this.a = b;
        this.b = encVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        enc encVar = this.b;
        switch (b) {
            case 0:
                encVar.u0.b();
                return;
            case 1:
                encVar.u0.b();
                return;
            case 2:
                encVar.u0.b();
                return;
            case 3:
                mmc mmcVar = encVar.a0;
                mmcVar.d0 = false;
                mmcVar.invalidate();
                return;
            case 4:
                encVar.u0.b();
                return;
            case 5:
                encVar.q0 = encVar.p0;
                encVar.y();
                return;
            case 6:
                encVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                encVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                encVar.e.getLocationOnScreen(iArr);
                encVar.e.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                encVar.e.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                encVar.h.getLocationOnScreen(iArr);
                encVar.h.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                encVar.h.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                encVar.f.getLocationOnScreen(iArr);
                encVar.f.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                encVar.f.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                encVar.n.getLocationOnScreen(iArr);
                encVar.n.setTranslationX((((encVar.f0.getWidth() + i) - iArr[0]) - gl.M(49.0f)) - gl.M(60.0f));
                encVar.n.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                encVar.n.setAlpha(1.0f);
                encVar.e.setAlpha(1.0f);
                encVar.h.setAlpha(1.0f);
                encVar.f.setAlpha(1.0f);
                encVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                encVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                encVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                encVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                encVar.u0.b();
                return;
            case 9:
                int i3 = kha.b1;
                if (i3 < 2) {
                    kha.b1 = i3 + 1;
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", kha.b1);
                    edit.apply();
                    encVar.O0.setTranslationY(encVar.O.getY() + gl.M(36.0f));
                    encVar.O0.w();
                    return;
                }
                return;
            case 10:
                encVar.u0.b();
                return;
            case 11:
                encVar.u0.setAlpha(1.0f);
                encVar.u0.invalidate();
                ValueAnimator a = encVar.a(true);
                encVar.I.setAlpha(0.0f);
                encVar.J.setAlpha(0.0f);
                encVar.O.setAlpha(0.0f);
                encVar.Y.setAlpha(0.0f);
                encVar.j0.setAlpha(0.0f);
                encVar.h0.setAlpha(0.0f);
                encVar.i0.setAlpha(0.0f);
                encVar.L.setAlpha(0.0f);
                encVar.M0.setAlpha(0.0f);
                encVar.Z.c0 = true;
                gl.e3(new fmc(encVar, a, (byte) 3), 32L);
                return;
            case 12:
                encVar.R0 = false;
                qpc qpcVar = encVar.N0;
                if (qpcVar == null || !qpcVar.W) {
                    z = false;
                }
                if (encVar.z0 && encVar.x0 && !encVar.C0 && !z) {
                    encVar.K0 = System.currentTimeMillis();
                    encVar.r(false);
                    encVar.q0 = encVar.p0;
                    encVar.y();
                    return;
                }
                return;
            case 13:
                if (encVar.p0 == 3) {
                    encVar.E.b(true, false);
                    ppc ppcVar = encVar.w;
                    if (!ppcVar.S) {
                        ppcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!encVar.G0 && !encVar.E0) {
                    encVar.g();
                    return;
                }
                return;
        }
    }
}
