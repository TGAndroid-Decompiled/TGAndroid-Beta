package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class luc implements Runnable {
    public final byte a;
    public final avc b;

    public luc(avc avcVar, byte b) {
        this.a = b;
        this.b = avcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        avc avcVar = this.b;
        switch (b) {
            case 0:
                avcVar.u0.b();
                return;
            case 1:
                avcVar.u0.b();
                return;
            case 2:
                avcVar.u0.b();
                return;
            case 3:
                iuc iucVar = avcVar.a0;
                iucVar.d0 = false;
                iucVar.invalidate();
                return;
            case 4:
                avcVar.u0.b();
                return;
            case 5:
                avcVar.q0 = avcVar.p0;
                avcVar.y();
                return;
            case 6:
                avcVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                avcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                avcVar.e.getLocationOnScreen(iArr);
                avcVar.e.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                avcVar.e.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                avcVar.h.getLocationOnScreen(iArr);
                avcVar.h.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                avcVar.h.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                avcVar.f.getLocationOnScreen(iArr);
                avcVar.f.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                avcVar.f.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                avcVar.n.getLocationOnScreen(iArr);
                avcVar.n.setTranslationX((((avcVar.f0.getWidth() + i) - iArr[0]) - bm.M(49.0f)) - bm.M(60.0f));
                avcVar.n.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                avcVar.n.setAlpha(1.0f);
                avcVar.e.setAlpha(1.0f);
                avcVar.h.setAlpha(1.0f);
                avcVar.f.setAlpha(1.0f);
                avcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                avcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                avcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                avcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                avcVar.u0.b();
                return;
            case 9:
                int i3 = joa.b1;
                if (i3 < 2) {
                    joa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = oj7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", joa.b1);
                    edit.apply();
                    avcVar.O0.setTranslationY(avcVar.O.getY() + bm.M(36.0f));
                    avcVar.O0.w();
                    return;
                }
                return;
            case 10:
                avcVar.u0.b();
                return;
            case 11:
                avcVar.u0.setAlpha(1.0f);
                avcVar.u0.invalidate();
                ValueAnimator a = avcVar.a(true);
                avcVar.I.setAlpha(0.0f);
                avcVar.J.setAlpha(0.0f);
                avcVar.O.setAlpha(0.0f);
                avcVar.Y.setAlpha(0.0f);
                avcVar.j0.setAlpha(0.0f);
                avcVar.h0.setAlpha(0.0f);
                avcVar.i0.setAlpha(0.0f);
                avcVar.L.setAlpha(0.0f);
                avcVar.M0.setAlpha(0.0f);
                avcVar.Z.c0 = true;
                bm.g3(new hlc(avcVar, a, (byte) 27), 32L);
                return;
            case 12:
                avcVar.R0 = false;
                mxc mxcVar = avcVar.N0;
                if (mxcVar == null || !mxcVar.W) {
                    z = false;
                }
                if (avcVar.z0 && avcVar.x0 && !avcVar.C0 && !z) {
                    avcVar.K0 = System.currentTimeMillis();
                    avcVar.r(false);
                    avcVar.q0 = avcVar.p0;
                    avcVar.y();
                    return;
                }
                return;
            case 13:
                if (avcVar.p0 == 3) {
                    avcVar.E.b(true, false);
                    lxc lxcVar = avcVar.w;
                    if (!lxcVar.S) {
                        lxcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!avcVar.G0 && !avcVar.E0) {
                    avcVar.g();
                    return;
                }
                return;
        }
    }
}
