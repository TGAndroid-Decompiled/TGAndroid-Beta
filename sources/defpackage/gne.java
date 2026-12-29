package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class gne implements Runnable {
    public final byte a;
    public final ooe b;

    public gne(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        ooe ooeVar = this.b;
        switch (b) {
            case 0:
                ooeVar.e0 = false;
                int i2 = ooeVar.b0;
                int i3 = ooeVar.c0;
                wle wleVar = ooeVar.w;
                int i4 = ooeVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        wleVar.c = i2;
                        yle.s1(false, false);
                    } else if (i3 == 1) {
                        wleVar.d = i2;
                        yle.s1(true, true);
                        ooeVar.z0.n1();
                        ooeVar.a0.setHasChanges(ooeVar.d1(ooeVar.n));
                        ooeVar.A1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        wleVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = yle.C0(yle.ze);
                        if (i2 == 0 && C0 != 0) {
                            wleVar.k = 4294967296L;
                        } else {
                            wleVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = yle.C0(yle.Ae);
                        if (i2 == 0 && C02 != 0) {
                            wleVar.l = 4294967296L;
                        } else {
                            wleVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = yle.C0(yle.Be);
                        if (i2 == 0 && C03 != 0) {
                            wleVar.m = 4294967296L;
                        } else {
                            wleVar.m = i2;
                        }
                    }
                    yle.s1(true, false);
                    ooeVar.a0.setHasChanges(ooeVar.d1(ooeVar.n));
                    ooeVar.A1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        wleVar.e = i2;
                    } else if (i3 == 1) {
                        wleVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = wleVar.g;
                        wleVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                ooeVar.A0.s(0);
                            }
                        } else if (i2 != 0) {
                            ooeVar.A0.i(0);
                            ooeVar.s1();
                        }
                    } else {
                        wleVar.h = i2;
                    }
                    int i6 = ooeVar.c0;
                    if (i6 >= 0) {
                        ooeVar.P0[1].b(i6, i2);
                    }
                    yle.s1(true, true);
                    ooeVar.z0.n1();
                    ooeVar.a0.setHasChanges(ooeVar.d1(ooeVar.n));
                    ooeVar.A1(true);
                }
                int size = ooeVar.n0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    cne cneVar = (cne) ooeVar.n0.get(i7);
                    cneVar.e(ooeVar.getThemedColor(cneVar.e), false, false);
                }
                ooeVar.s0.n1();
                ooeVar.z0.n1();
                u91 u91Var = ooeVar.f0;
                if (u91Var != null) {
                    u91Var.invalidate();
                }
                ooeVar.c0 = -1;
                return;
            case 1:
                ooeVar.presentFragment(sbb.m0(ooeVar.getMessagesController().O0(Long.valueOf(-ooeVar.O1)), true));
                return;
            case 2:
                ooeVar.u1.t(false);
                boolean a = ooeVar.a.a();
                ic9 ic9Var = ooeVar.S1;
                if (a) {
                    i = ic9Var.e[0];
                } else {
                    i = 0;
                }
                ic9Var.L(i);
                ic9 ic9Var2 = ooeVar.S1;
                if (ic9Var2 != null) {
                    ic9Var2.start();
                }
                ooeVar.o1(false);
                ooeVar.f1();
                ooeVar.w1();
                if (ooeVar.n0 != null) {
                    for (int i8 = 0; i8 < ooeVar.n0.size(); i8++) {
                        ((cne) ooeVar.n0.get(i8)).e(ooeVar.getThemedColor(((cne) ooeVar.n0.get(i8)).e), false, false);
                    }
                }
                if (ooeVar.R1) {
                    hoe hoeVar = ooeVar.u1;
                    if (hoeVar != null && hoeVar.a()) {
                        ooeVar.W1.setVisibility(0);
                        ooeVar.W1.a(ooeVar.s1);
                    } else {
                        ooeVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = ooeVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ooeVar.U1.cancel();
                    }
                    float f2 = ooeVar.t1;
                    if (ooeVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    ooeVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new jib(ooeVar, (byte) 7));
                    ooeVar.U1.addListener(new yne(ooeVar, (byte) 7));
                    ooeVar.U1.setDuration(250L);
                    ooeVar.U1.setInterpolator(i63.f);
                    ooeVar.U1.start();
                    return;
                }
                return;
            default:
                if (ooeVar.getParentActivity() != null && ooeVar.getParentActivity() != null) {
                    boolean z = apa.a;
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    int i9 = apa.Q + 1;
                    apa.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    bn5 bn5Var = new bn5(7, null, ooeVar.getParentActivity(), true);
                    bn5Var.setAlpha(0.0f);
                    bn5Var.setVisibility(4);
                    bn5Var.setShowingDuration(4000L);
                    ooeVar.p0.addView(bn5Var, euh.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (ooeVar.u1.a()) {
                        bn5Var.setText(fj6.M0(2131746411, null));
                    } else {
                        bn5Var.setText(fj6.M0(2131746410, null));
                    }
                    bn5Var.b();
                    bn5Var.c(ooeVar.T1);
                    bn5Var.setExtraTranslationY(-nm.M(14.0f));
                    return;
                }
                return;
        }
    }
}
