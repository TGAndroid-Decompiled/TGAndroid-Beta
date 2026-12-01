package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class dub implements Runnable {
    public final byte a;
    public final pvb b;

    public dub(pvb pvbVar, byte b) {
        this.a = b;
        this.b = pvbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        pvb pvbVar = this.b;
        switch (b) {
            case 0:
                pvbVar.b0 = false;
                int i2 = pvbVar.Y;
                int i3 = pvbVar.Z;
                xsb xsbVar = pvbVar.w;
                int i4 = pvbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        xsbVar.c = i2;
                        zsb.r1(false, false);
                    } else if (i3 == 1) {
                        xsbVar.d = i2;
                        zsb.r1(true, true);
                        pvbVar.w0.l1();
                        pvbVar.X.setHasChanges(pvbVar.U0(pvbVar.n));
                        pvbVar.q1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        xsbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = zsb.C0(zsb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            xsbVar.k = 4294967296L;
                        } else {
                            xsbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = zsb.C0(zsb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            xsbVar.l = 4294967296L;
                        } else {
                            xsbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = zsb.C0(zsb.He);
                        if (i2 == 0 && C03 != 0) {
                            xsbVar.m = 4294967296L;
                        } else {
                            xsbVar.m = i2;
                        }
                    }
                    zsb.r1(true, false);
                    pvbVar.X.setHasChanges(pvbVar.U0(pvbVar.n));
                    pvbVar.q1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        xsbVar.e = i2;
                    } else if (i3 == 1) {
                        xsbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = xsbVar.g;
                        xsbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                pvbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            pvbVar.x0.i(0);
                            pvbVar.i1();
                        }
                    } else {
                        xsbVar.h = i2;
                    }
                    int i6 = pvbVar.Z;
                    if (i6 >= 0) {
                        pvbVar.M0[1].b(i6, i2);
                    }
                    zsb.r1(true, true);
                    pvbVar.w0.l1();
                    pvbVar.X.setHasChanges(pvbVar.U0(pvbVar.n));
                    pvbVar.q1(true);
                }
                int size = pvbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ztb ztbVar = (ztb) pvbVar.k0.get(i7);
                    ztbVar.e(pvbVar.getThemedColor(ztbVar.e), false, false);
                }
                pvbVar.p0.l1();
                pvbVar.w0.l1();
                m81 m81Var = pvbVar.c0;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                pvbVar.Z = -1;
                return;
            case 1:
                pvbVar.presentFragment(s6b.d0(pvbVar.getMessagesController().M0(Long.valueOf(-pvbVar.L1)), true));
                return;
            case 2:
                pvbVar.r1.K(false);
                boolean b2 = pvbVar.a.b();
                o69 o69Var = pvbVar.P1;
                if (b2) {
                    i = o69Var.e[0];
                } else {
                    i = 0;
                }
                o69Var.K(i);
                o69 o69Var2 = pvbVar.P1;
                if (o69Var2 != null) {
                    o69Var2.start();
                }
                pvbVar.f1(false);
                pvbVar.W0();
                pvbVar.m1();
                if (pvbVar.k0 != null) {
                    for (int i8 = 0; i8 < pvbVar.k0.size(); i8++) {
                        ((ztb) pvbVar.k0.get(i8)).e(pvbVar.getThemedColor(((ztb) pvbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (pvbVar.O1) {
                    hvb hvbVar = pvbVar.r1;
                    if (hvbVar != null && hvbVar.b()) {
                        pvbVar.T1.setVisibility(0);
                        pvbVar.T1.a(pvbVar.p1);
                    } else {
                        pvbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = pvbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        pvbVar.R1.cancel();
                    }
                    float f2 = pvbVar.q1;
                    if (pvbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    pvbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new jia(pvbVar, (byte) 26));
                    pvbVar.R1.addListener(new uub(pvbVar, (byte) 5));
                    pvbVar.R1.setDuration(250L);
                    pvbVar.R1.setInterpolator(q53.f);
                    pvbVar.R1.start();
                    return;
                }
                return;
            default:
                if (pvbVar.getParentActivity() != null && pvbVar.getParentActivity() != null) {
                    boolean z = sja.a;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    int i9 = sja.R + 1;
                    sja.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    lj5 lj5Var = new lj5(7, null, pvbVar.getParentActivity(), true);
                    lj5Var.setAlpha(0.0f);
                    lj5Var.setVisibility(4);
                    lj5Var.setShowingDuration(4000L);
                    pvbVar.m0.addView(lj5Var, rxe.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (pvbVar.r1.b()) {
                        lj5Var.setText(ue6.M0(2131746599, null));
                    } else {
                        lj5Var.setText(ue6.M0(2131746598, null));
                    }
                    lj5Var.b();
                    lj5Var.c(pvbVar.Q1);
                    lj5Var.setExtraTranslationY(-gl.M(14.0f));
                    return;
                }
                return;
        }
    }
}
