package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class anc implements Runnable {
    public final byte a;
    public final pnc b;

    public anc(pnc pncVar, byte b) {
        this.a = b;
        this.b = pncVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        pnc pncVar = this.b;
        switch (b) {
            case 0:
                pncVar.u0.b();
                return;
            case 1:
                pncVar.u0.b();
                return;
            case 2:
                pncVar.u0.b();
                return;
            case 3:
                wmc wmcVar = pncVar.a0;
                wmcVar.d0 = false;
                wmcVar.invalidate();
                return;
            case 4:
                pncVar.u0.b();
                return;
            case 5:
                pncVar.q0 = pncVar.p0;
                pncVar.y();
                return;
            case 6:
                pncVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                pncVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                pncVar.e.getLocationOnScreen(iArr);
                pncVar.e.setTranslationX(hm.L(42.0f) + (i - iArr[0]));
                pncVar.e.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.h.getLocationOnScreen(iArr);
                pncVar.h.setTranslationX(hm.L(42.0f) + (i - iArr[0]));
                pncVar.h.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.f.getLocationOnScreen(iArr);
                pncVar.f.setTranslationX(hm.L(42.0f) + (i - iArr[0]));
                pncVar.f.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.n.getLocationOnScreen(iArr);
                pncVar.n.setTranslationX((((pncVar.f0.getWidth() + i) - iArr[0]) - hm.L(49.0f)) - hm.L(60.0f));
                pncVar.n.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.n.setAlpha(1.0f);
                pncVar.e.setAlpha(1.0f);
                pncVar.h.setAlpha(1.0f);
                pncVar.f.setAlpha(1.0f);
                pncVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pncVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pncVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pncVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                pncVar.u0.b();
                return;
            case 9:
                int i3 = rha.b1;
                if (i3 < 2) {
                    rha.b1 = i3 + 1;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", rha.b1);
                    edit.apply();
                    pncVar.O0.setTranslationY(pncVar.O.getY() + hm.L(36.0f));
                    pncVar.O0.w();
                    return;
                }
                return;
            case 10:
                pncVar.u0.b();
                return;
            case 11:
                pncVar.u0.setAlpha(1.0f);
                pncVar.u0.invalidate();
                ValueAnimator a = pncVar.a(true);
                pncVar.I.setAlpha(0.0f);
                pncVar.J.setAlpha(0.0f);
                pncVar.O.setAlpha(0.0f);
                pncVar.Y.setAlpha(0.0f);
                pncVar.j0.setAlpha(0.0f);
                pncVar.h0.setAlpha(0.0f);
                pncVar.i0.setAlpha(0.0f);
                pncVar.L.setAlpha(0.0f);
                pncVar.M0.setAlpha(0.0f);
                pncVar.Z.c0 = true;
                hm.d3(new xmc(pncVar, a, (byte) 1), 32L);
                return;
            case 12:
                pncVar.R0 = false;
                aqc aqcVar = pncVar.N0;
                if (aqcVar == null || !aqcVar.W) {
                    z = false;
                }
                if (pncVar.z0 && pncVar.x0 && !pncVar.C0 && !z) {
                    pncVar.K0 = System.currentTimeMillis();
                    pncVar.r(false);
                    pncVar.q0 = pncVar.p0;
                    pncVar.y();
                    return;
                }
                return;
            case 13:
                if (pncVar.p0 == 3) {
                    pncVar.E.b(true, false);
                    zpc zpcVar = pncVar.w;
                    if (!zpcVar.S) {
                        zpcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!pncVar.G0 && !pncVar.E0) {
                    pncVar.g();
                    return;
                }
                return;
        }
    }
}
