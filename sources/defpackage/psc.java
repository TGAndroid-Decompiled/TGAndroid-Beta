package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class psc implements Runnable {
    public final byte a;
    public final etc b;

    public psc(etc etcVar, byte b) {
        this.a = b;
        this.b = etcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        etc etcVar = this.b;
        switch (b) {
            case 0:
                etcVar.u0.b();
                return;
            case 1:
                etcVar.u0.b();
                return;
            case 2:
                etcVar.u0.b();
                return;
            case 3:
                msc mscVar = etcVar.a0;
                mscVar.d0 = false;
                mscVar.invalidate();
                return;
            case 4:
                etcVar.u0.b();
                return;
            case 5:
                etcVar.q0 = etcVar.p0;
                etcVar.y();
                return;
            case 6:
                etcVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                etcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                etcVar.e.getLocationOnScreen(iArr);
                etcVar.e.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                etcVar.e.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                etcVar.h.getLocationOnScreen(iArr);
                etcVar.h.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                etcVar.h.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                etcVar.f.getLocationOnScreen(iArr);
                etcVar.f.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                etcVar.f.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                etcVar.n.getLocationOnScreen(iArr);
                etcVar.n.setTranslationX((((etcVar.f0.getWidth() + i) - iArr[0]) - bm.M(49.0f)) - bm.M(60.0f));
                etcVar.n.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                etcVar.n.setAlpha(1.0f);
                etcVar.e.setAlpha(1.0f);
                etcVar.h.setAlpha(1.0f);
                etcVar.f.setAlpha(1.0f);
                etcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                etcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                etcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                etcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                etcVar.u0.b();
                return;
            case 9:
                int i3 = bna.a1;
                if (i3 < 2) {
                    bna.a1 = i3 + 1;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", bna.a1);
                    edit.apply();
                    etcVar.O0.setTranslationY(etcVar.O.getY() + bm.M(36.0f));
                    etcVar.O0.w();
                    return;
                }
                return;
            case 10:
                etcVar.u0.b();
                return;
            case 11:
                etcVar.u0.setAlpha(1.0f);
                etcVar.u0.invalidate();
                ValueAnimator a = etcVar.a(true);
                etcVar.I.setAlpha(0.0f);
                etcVar.J.setAlpha(0.0f);
                etcVar.O.setAlpha(0.0f);
                etcVar.Y.setAlpha(0.0f);
                etcVar.j0.setAlpha(0.0f);
                etcVar.h0.setAlpha(0.0f);
                etcVar.i0.setAlpha(0.0f);
                etcVar.L.setAlpha(0.0f);
                etcVar.M0.setAlpha(0.0f);
                etcVar.Z.c0 = true;
                bm.g3(new rjc(etcVar, a, (byte) 26), 32L);
                return;
            case 12:
                etcVar.R0 = false;
                pvc pvcVar = etcVar.N0;
                if (pvcVar == null || !pvcVar.W) {
                    z = false;
                }
                if (etcVar.z0 && etcVar.x0 && !etcVar.C0 && !z) {
                    etcVar.K0 = System.currentTimeMillis();
                    etcVar.r(false);
                    etcVar.q0 = etcVar.p0;
                    etcVar.y();
                    return;
                }
                return;
            case 13:
                if (etcVar.p0 == 3) {
                    etcVar.E.b(true, false);
                    ovc ovcVar = etcVar.w;
                    if (!ovcVar.S) {
                        ovcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!etcVar.G0 && !etcVar.E0) {
                    etcVar.g();
                    return;
                }
                return;
        }
    }
}
