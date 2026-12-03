package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class aqc implements Runnable {
    public final byte a;
    public final qqc b;

    public aqc(qqc qqcVar, byte b) {
        this.a = b;
        this.b = qqcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                qqcVar.u0.b();
                return;
            case 1:
                qqcVar.u0.b();
                return;
            case 2:
                qqcVar.u0.b();
                return;
            case 3:
                xpc xpcVar = qqcVar.a0;
                xpcVar.d0 = false;
                xpcVar.invalidate();
                return;
            case 4:
                qqcVar.u0.b();
                return;
            case 5:
                qqcVar.q0 = qqcVar.p0;
                qqcVar.y();
                return;
            case 6:
                qqcVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                qqcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                qqcVar.e.getLocationOnScreen(iArr);
                qqcVar.e.setTranslationX(pl.M(42.0f) + (i - iArr[0]));
                qqcVar.e.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                qqcVar.h.getLocationOnScreen(iArr);
                qqcVar.h.setTranslationX(pl.M(42.0f) + (i - iArr[0]));
                qqcVar.h.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                qqcVar.f.getLocationOnScreen(iArr);
                qqcVar.f.setTranslationX(pl.M(42.0f) + (i - iArr[0]));
                qqcVar.f.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                qqcVar.n.getLocationOnScreen(iArr);
                qqcVar.n.setTranslationX((((qqcVar.f0.getWidth() + i) - iArr[0]) - pl.M(49.0f)) - pl.M(60.0f));
                qqcVar.n.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                qqcVar.n.setAlpha(1.0f);
                qqcVar.e.setAlpha(1.0f);
                qqcVar.h.setAlpha(1.0f);
                qqcVar.f.setAlpha(1.0f);
                qqcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                qqcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                qqcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                qqcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                qqcVar.u0.b();
                return;
            case 9:
                int i3 = mka.a1;
                if (i3 < 2) {
                    mka.a1 = i3 + 1;
                    SharedPreferences.Editor edit = ah7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", mka.a1);
                    edit.apply();
                    qqcVar.O0.setTranslationY(qqcVar.O.getY() + pl.M(36.0f));
                    qqcVar.O0.w();
                    return;
                }
                return;
            case 10:
                qqcVar.u0.b();
                return;
            case 11:
                qqcVar.u0.setAlpha(1.0f);
                qqcVar.u0.invalidate();
                ValueAnimator a = qqcVar.a(true);
                qqcVar.I.setAlpha(0.0f);
                qqcVar.J.setAlpha(0.0f);
                qqcVar.O.setAlpha(0.0f);
                qqcVar.Y.setAlpha(0.0f);
                qqcVar.j0.setAlpha(0.0f);
                qqcVar.h0.setAlpha(0.0f);
                qqcVar.i0.setAlpha(0.0f);
                qqcVar.L.setAlpha(0.0f);
                qqcVar.M0.setAlpha(0.0f);
                qqcVar.Z.c0 = true;
                pl.f3(new jmc(qqcVar, a, (byte) 5), 32L);
                return;
            case 12:
                qqcVar.R0 = false;
                atc atcVar = qqcVar.N0;
                if (atcVar == null || !atcVar.W) {
                    z = false;
                }
                if (qqcVar.z0 && qqcVar.x0 && !qqcVar.C0 && !z) {
                    qqcVar.K0 = System.currentTimeMillis();
                    qqcVar.r(false);
                    qqcVar.q0 = qqcVar.p0;
                    qqcVar.y();
                    return;
                }
                return;
            case 13:
                if (qqcVar.p0 == 3) {
                    qqcVar.E.b(true, false);
                    zsc zscVar = qqcVar.w;
                    if (!zscVar.S) {
                        zscVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!qqcVar.G0 && !qqcVar.E0) {
                    qqcVar.g();
                    return;
                }
                return;
        }
    }
}
