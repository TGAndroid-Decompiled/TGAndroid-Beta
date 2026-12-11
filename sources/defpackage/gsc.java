package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class gsc implements Runnable {
    public final byte a;
    public final vsc b;

    public gsc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                vscVar.u0.b();
                return;
            case 1:
                vscVar.u0.b();
                return;
            case 2:
                vscVar.u0.b();
                return;
            case 3:
                dsc dscVar = vscVar.a0;
                dscVar.d0 = false;
                dscVar.invalidate();
                return;
            case 4:
                vscVar.u0.b();
                return;
            case 5:
                vscVar.q0 = vscVar.p0;
                vscVar.y();
                return;
            case 6:
                vscVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                vscVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                vscVar.e.getLocationOnScreen(iArr);
                vscVar.e.setTranslationX(am.M(42.0f) + (i - iArr[0]));
                vscVar.e.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.h.getLocationOnScreen(iArr);
                vscVar.h.setTranslationX(am.M(42.0f) + (i - iArr[0]));
                vscVar.h.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.f.getLocationOnScreen(iArr);
                vscVar.f.setTranslationX(am.M(42.0f) + (i - iArr[0]));
                vscVar.f.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.n.getLocationOnScreen(iArr);
                vscVar.n.setTranslationX((((vscVar.f0.getWidth() + i) - iArr[0]) - am.M(49.0f)) - am.M(60.0f));
                vscVar.n.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.n.setAlpha(1.0f);
                vscVar.e.setAlpha(1.0f);
                vscVar.h.setAlpha(1.0f);
                vscVar.f.setAlpha(1.0f);
                vscVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vscVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vscVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vscVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                vscVar.u0.b();
                return;
            case 9:
                int i3 = uma.a1;
                if (i3 < 2) {
                    uma.a1 = i3 + 1;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", uma.a1);
                    edit.apply();
                    vscVar.O0.setTranslationY(vscVar.O.getY() + am.M(36.0f));
                    vscVar.O0.w();
                    return;
                }
                return;
            case 10:
                vscVar.u0.b();
                return;
            case 11:
                vscVar.u0.setAlpha(1.0f);
                vscVar.u0.invalidate();
                ValueAnimator a = vscVar.a(true);
                vscVar.I.setAlpha(0.0f);
                vscVar.J.setAlpha(0.0f);
                vscVar.O.setAlpha(0.0f);
                vscVar.Y.setAlpha(0.0f);
                vscVar.j0.setAlpha(0.0f);
                vscVar.h0.setAlpha(0.0f);
                vscVar.i0.setAlpha(0.0f);
                vscVar.L.setAlpha(0.0f);
                vscVar.M0.setAlpha(0.0f);
                vscVar.Z.c0 = true;
                am.g3(new hjc(vscVar, a, (byte) 26), 32L);
                return;
            case 12:
                vscVar.R0 = false;
                fvc fvcVar = vscVar.N0;
                if (fvcVar == null || !fvcVar.W) {
                    z = false;
                }
                if (vscVar.z0 && vscVar.x0 && !vscVar.C0 && !z) {
                    vscVar.K0 = System.currentTimeMillis();
                    vscVar.r(false);
                    vscVar.q0 = vscVar.p0;
                    vscVar.y();
                    return;
                }
                return;
            case 13:
                if (vscVar.p0 == 3) {
                    vscVar.E.b(true, false);
                    evc evcVar = vscVar.w;
                    if (!evcVar.S) {
                        evcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!vscVar.G0 && !vscVar.E0) {
                    vscVar.g();
                    return;
                }
                return;
        }
    }
}
