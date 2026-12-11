package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class nxb implements Runnable {
    public final byte a;
    public final zyb b;

    public nxb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                zybVar.b0 = false;
                int i2 = zybVar.Y;
                int i3 = zybVar.Z;
                hwb hwbVar = zybVar.w;
                int i4 = zybVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        hwbVar.c = i2;
                        jwb.t1(false, false);
                    } else if (i3 == 1) {
                        hwbVar.d = i2;
                        jwb.t1(true, true);
                        zybVar.w0.m1();
                        zybVar.X.setHasChanges(zybVar.W0(zybVar.n));
                        zybVar.s1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        hwbVar.j = i2;
                    } else if (i3 == 1) {
                        int D0 = jwb.D0(jwb.Fe);
                        if (i2 == 0 && D0 != 0) {
                            hwbVar.k = 4294967296L;
                        } else {
                            hwbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int D02 = jwb.D0(jwb.Ge);
                        if (i2 == 0 && D02 != 0) {
                            hwbVar.l = 4294967296L;
                        } else {
                            hwbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int D03 = jwb.D0(jwb.He);
                        if (i2 == 0 && D03 != 0) {
                            hwbVar.m = 4294967296L;
                        } else {
                            hwbVar.m = i2;
                        }
                    }
                    jwb.t1(true, false);
                    zybVar.X.setHasChanges(zybVar.W0(zybVar.n));
                    zybVar.s1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        hwbVar.e = i2;
                    } else if (i3 == 1) {
                        hwbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = hwbVar.g;
                        hwbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                zybVar.x0.r(0);
                            }
                        } else if (i2 != 0) {
                            zybVar.x0.i(0);
                            zybVar.k1();
                        }
                    } else {
                        hwbVar.h = i2;
                    }
                    int i6 = zybVar.Z;
                    if (i6 >= 0) {
                        zybVar.M0[1].b(i6, i2);
                    }
                    jwb.t1(true, true);
                    zybVar.w0.m1();
                    zybVar.X.setHasChanges(zybVar.W0(zybVar.n));
                    zybVar.s1(true);
                }
                int size = zybVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    jxb jxbVar = (jxb) zybVar.k0.get(i7);
                    jxbVar.e(zybVar.getThemedColor(jxbVar.e), false, false);
                }
                zybVar.p0.m1();
                zybVar.w0.m1();
                k91 k91Var = zybVar.c0;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                zybVar.Z = -1;
                return;
            case 1:
                zybVar.presentFragment(cab.f0(zybVar.getMessagesController().M0(Long.valueOf(-zybVar.L1)), true));
                return;
            case 2:
                zybVar.r1.y(false);
                boolean b2 = zybVar.a.b();
                z99 z99Var = zybVar.P1;
                if (b2) {
                    i = z99Var.e[0];
                } else {
                    i = 0;
                }
                z99Var.L(i);
                z99 z99Var2 = zybVar.P1;
                if (z99Var2 != null) {
                    z99Var2.start();
                }
                zybVar.h1(false);
                zybVar.Y0();
                zybVar.o1();
                if (zybVar.k0 != null) {
                    for (int i8 = 0; i8 < zybVar.k0.size(); i8++) {
                        ((jxb) zybVar.k0.get(i8)).e(zybVar.getThemedColor(((jxb) zybVar.k0.get(i8)).e), false, false);
                    }
                }
                if (zybVar.O1) {
                    ryb rybVar = zybVar.r1;
                    if (rybVar != null && rybVar.b()) {
                        zybVar.T1.setVisibility(0);
                        zybVar.T1.a(zybVar.p1);
                    } else {
                        zybVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = zybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        zybVar.R1.cancel();
                    }
                    float f2 = zybVar.q1;
                    if (zybVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    zybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new pmb(zybVar, (byte) 2));
                    zybVar.R1.addListener(new eyb(zybVar, (byte) 5));
                    zybVar.R1.setDuration(250L);
                    zybVar.R1.setInterpolator(r63.f);
                    zybVar.R1.start();
                    return;
                }
                return;
            default:
                if (zybVar.getParentActivity() != null && zybVar.getParentActivity() != null) {
                    boolean z = uma.a;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    int i9 = uma.R + 1;
                    uma.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    yl5 yl5Var = new yl5(7, null, zybVar.getParentActivity(), true);
                    yl5Var.setAlpha(0.0f);
                    yl5Var.setVisibility(4);
                    yl5Var.setShowingDuration(4000L);
                    zybVar.m0.addView(yl5Var, b1f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (zybVar.r1.b()) {
                        yl5Var.setText(jh6.M0(2131746538, null));
                    } else {
                        yl5Var.setText(jh6.M0(2131746537, null));
                    }
                    yl5Var.b();
                    yl5Var.c(zybVar.Q1);
                    yl5Var.setExtraTranslationY(-am.M(14.0f));
                    return;
                }
                return;
        }
    }
}
