package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class cpc implements Runnable {
    public final byte a;
    public final spc b;

    public cpc(spc spcVar, byte b) {
        this.a = b;
        this.b = spcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        spc spcVar = this.b;
        switch (b) {
            case 0:
                spcVar.u0.b();
                return;
            case 1:
                spcVar.u0.b();
                return;
            case 2:
                spcVar.u0.b();
                return;
            case 3:
                zoc zocVar = spcVar.a0;
                zocVar.d0 = false;
                zocVar.invalidate();
                return;
            case 4:
                spcVar.u0.b();
                return;
            case 5:
                spcVar.q0 = spcVar.p0;
                spcVar.y();
                return;
            case 6:
                spcVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                spcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                spcVar.e.getLocationOnScreen(iArr);
                spcVar.e.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                spcVar.e.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                spcVar.h.getLocationOnScreen(iArr);
                spcVar.h.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                spcVar.h.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                spcVar.f.getLocationOnScreen(iArr);
                spcVar.f.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                spcVar.f.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                spcVar.n.getLocationOnScreen(iArr);
                spcVar.n.setTranslationX((((spcVar.f0.getWidth() + i) - iArr[0]) - gl.M(49.0f)) - gl.M(60.0f));
                spcVar.n.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                spcVar.n.setAlpha(1.0f);
                spcVar.e.setAlpha(1.0f);
                spcVar.h.setAlpha(1.0f);
                spcVar.f.setAlpha(1.0f);
                spcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                spcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                spcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                spcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                spcVar.u0.b();
                return;
            case 9:
                int i3 = vja.b1;
                if (i3 < 2) {
                    vja.b1 = i3 + 1;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", vja.b1);
                    edit.apply();
                    spcVar.O0.setTranslationY(spcVar.O.getY() + gl.M(36.0f));
                    spcVar.O0.w();
                    return;
                }
                return;
            case 10:
                spcVar.u0.b();
                return;
            case 11:
                spcVar.u0.setAlpha(1.0f);
                spcVar.u0.invalidate();
                ValueAnimator a = spcVar.a(true);
                spcVar.I.setAlpha(0.0f);
                spcVar.J.setAlpha(0.0f);
                spcVar.O.setAlpha(0.0f);
                spcVar.Y.setAlpha(0.0f);
                spcVar.j0.setAlpha(0.0f);
                spcVar.h0.setAlpha(0.0f);
                spcVar.i0.setAlpha(0.0f);
                spcVar.L.setAlpha(0.0f);
                spcVar.M0.setAlpha(0.0f);
                spcVar.Z.c0 = true;
                gl.e3(new roc(spcVar, a, (byte) 4), 32L);
                return;
            case 12:
                spcVar.R0 = false;
                dsc dscVar = spcVar.N0;
                if (dscVar == null || !dscVar.W) {
                    z = false;
                }
                if (spcVar.z0 && spcVar.x0 && !spcVar.C0 && !z) {
                    spcVar.K0 = System.currentTimeMillis();
                    spcVar.r(false);
                    spcVar.q0 = spcVar.p0;
                    spcVar.y();
                    return;
                }
                return;
            case 13:
                if (spcVar.p0 == 3) {
                    spcVar.E.b(true, false);
                    csc cscVar = spcVar.w;
                    if (!cscVar.S) {
                        cscVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!spcVar.G0 && !spcVar.E0) {
                    spcVar.g();
                    return;
                }
                return;
        }
    }
}
