package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class prc implements Runnable {
    public final byte a;
    public final esc b;

    public prc(esc escVar, byte b) {
        this.a = b;
        this.b = escVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        esc escVar = this.b;
        switch (b) {
            case 0:
                escVar.u0.b();
                return;
            case 1:
                escVar.u0.b();
                return;
            case 2:
                escVar.u0.b();
                return;
            case 3:
                mrc mrcVar = escVar.a0;
                mrcVar.d0 = false;
                mrcVar.invalidate();
                return;
            case 4:
                escVar.u0.b();
                return;
            case 5:
                escVar.q0 = escVar.p0;
                escVar.y();
                return;
            case 6:
                escVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                escVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                escVar.e.getLocationOnScreen(iArr);
                escVar.e.setTranslationX(pl.M(42.0f) + (i - iArr[0]));
                escVar.e.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                escVar.h.getLocationOnScreen(iArr);
                escVar.h.setTranslationX(pl.M(42.0f) + (i - iArr[0]));
                escVar.h.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                escVar.f.getLocationOnScreen(iArr);
                escVar.f.setTranslationX(pl.M(42.0f) + (i - iArr[0]));
                escVar.f.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                escVar.n.getLocationOnScreen(iArr);
                escVar.n.setTranslationX((((escVar.f0.getWidth() + i) - iArr[0]) - pl.M(49.0f)) - pl.M(60.0f));
                escVar.n.setTranslationY(pl.M(44.0f) + (i2 - iArr[1]));
                escVar.n.setAlpha(1.0f);
                escVar.e.setAlpha(1.0f);
                escVar.h.setAlpha(1.0f);
                escVar.f.setAlpha(1.0f);
                escVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                escVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                escVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                escVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                escVar.u0.b();
                return;
            case 9:
                int i3 = tla.a1;
                if (i3 < 2) {
                    tla.a1 = i3 + 1;
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", tla.a1);
                    edit.apply();
                    escVar.O0.setTranslationY(escVar.O.getY() + pl.M(36.0f));
                    escVar.O0.w();
                    return;
                }
                return;
            case 10:
                escVar.u0.b();
                return;
            case 11:
                escVar.u0.setAlpha(1.0f);
                escVar.u0.invalidate();
                ValueAnimator a = escVar.a(true);
                escVar.I.setAlpha(0.0f);
                escVar.J.setAlpha(0.0f);
                escVar.O.setAlpha(0.0f);
                escVar.Y.setAlpha(0.0f);
                escVar.j0.setAlpha(0.0f);
                escVar.h0.setAlpha(0.0f);
                escVar.i0.setAlpha(0.0f);
                escVar.L.setAlpha(0.0f);
                escVar.M0.setAlpha(0.0f);
                escVar.Z.c0 = true;
                pl.f3(new umc(escVar, a, (byte) 16), 32L);
                return;
            case 12:
                escVar.R0 = false;
                puc pucVar = escVar.N0;
                if (pucVar == null || !pucVar.W) {
                    z = false;
                }
                if (escVar.z0 && escVar.x0 && !escVar.C0 && !z) {
                    escVar.K0 = System.currentTimeMillis();
                    escVar.r(false);
                    escVar.q0 = escVar.p0;
                    escVar.y();
                    return;
                }
                return;
            case 13:
                if (escVar.p0 == 3) {
                    escVar.E.b(true, false);
                    ouc oucVar = escVar.w;
                    if (!oucVar.S) {
                        oucVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!escVar.G0 && !escVar.E0) {
                    escVar.g();
                    return;
                }
                return;
        }
    }
}
