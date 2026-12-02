package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class bvb implements Runnable {
    public final byte a;
    public final nwb b;

    public bvb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        nwb nwbVar = this.b;
        switch (b) {
            case 0:
                nwbVar.b0 = false;
                int i2 = nwbVar.Y;
                int i3 = nwbVar.Z;
                vtb vtbVar = nwbVar.w;
                int i4 = nwbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        vtbVar.c = i2;
                        xtb.r1(false, false);
                    } else if (i3 == 1) {
                        vtbVar.d = i2;
                        xtb.r1(true, true);
                        nwbVar.w0.m1();
                        nwbVar.X.setHasChanges(nwbVar.V0(nwbVar.n));
                        nwbVar.r1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        vtbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = xtb.C0(xtb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            vtbVar.k = 4294967296L;
                        } else {
                            vtbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = xtb.C0(xtb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            vtbVar.l = 4294967296L;
                        } else {
                            vtbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = xtb.C0(xtb.He);
                        if (i2 == 0 && C03 != 0) {
                            vtbVar.m = 4294967296L;
                        } else {
                            vtbVar.m = i2;
                        }
                    }
                    xtb.r1(true, false);
                    nwbVar.X.setHasChanges(nwbVar.V0(nwbVar.n));
                    nwbVar.r1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        vtbVar.e = i2;
                    } else if (i3 == 1) {
                        vtbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = vtbVar.g;
                        vtbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                nwbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            nwbVar.x0.i(0);
                            nwbVar.j1();
                        }
                    } else {
                        vtbVar.h = i2;
                    }
                    int i6 = nwbVar.Z;
                    if (i6 >= 0) {
                        nwbVar.M0[1].b(i6, i2);
                    }
                    xtb.r1(true, true);
                    nwbVar.w0.m1();
                    nwbVar.X.setHasChanges(nwbVar.V0(nwbVar.n));
                    nwbVar.r1(true);
                }
                int size = nwbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    xub xubVar = (xub) nwbVar.k0.get(i7);
                    xubVar.e(nwbVar.getThemedColor(xubVar.e), false, false);
                }
                nwbVar.p0.m1();
                nwbVar.w0.m1();
                y81 y81Var = nwbVar.c0;
                if (y81Var != null) {
                    y81Var.invalidate();
                }
                nwbVar.Z = -1;
                return;
            case 1:
                nwbVar.presentFragment(p7b.e0(nwbVar.getMessagesController().M0(Long.valueOf(-nwbVar.L1)), true));
                return;
            case 2:
                nwbVar.r1.E(false);
                boolean b2 = nwbVar.a.b();
                l79 l79Var = nwbVar.P1;
                if (b2) {
                    i = l79Var.e[0];
                } else {
                    i = 0;
                }
                l79Var.K(i);
                l79 l79Var2 = nwbVar.P1;
                if (l79Var2 != null) {
                    l79Var2.start();
                }
                nwbVar.g1(false);
                nwbVar.X0();
                nwbVar.n1();
                if (nwbVar.k0 != null) {
                    for (int i8 = 0; i8 < nwbVar.k0.size(); i8++) {
                        ((xub) nwbVar.k0.get(i8)).e(nwbVar.getThemedColor(((xub) nwbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (nwbVar.O1) {
                    fwb fwbVar = nwbVar.r1;
                    if (fwbVar != null && fwbVar.b()) {
                        nwbVar.T1.setVisibility(0);
                        nwbVar.T1.a(nwbVar.p1);
                    } else {
                        nwbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = nwbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nwbVar.R1.cancel();
                    }
                    float f2 = nwbVar.q1;
                    if (nwbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    nwbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new dja(nwbVar, (byte) 26));
                    nwbVar.R1.addListener(new svb(nwbVar, (byte) 5));
                    nwbVar.R1.setDuration(250L);
                    nwbVar.R1.setInterpolator(j63.f);
                    nwbVar.R1.start();
                    return;
                }
                return;
            default:
                if (nwbVar.getParentActivity() != null && nwbVar.getParentActivity() != null) {
                    boolean z = mka.a;
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    int i9 = mka.Q + 1;
                    mka.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    gk5 gk5Var = new gk5(7, null, nwbVar.getParentActivity(), true);
                    gk5Var.setAlpha(0.0f);
                    gk5Var.setVisibility(4);
                    gk5Var.setShowingDuration(4000L);
                    nwbVar.m0.addView(gk5Var, tye.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (nwbVar.r1.b()) {
                        gk5Var.setText(pf6.M0(2131746594, null));
                    } else {
                        gk5Var.setText(pf6.M0(2131746593, null));
                    }
                    gk5Var.b();
                    gk5Var.c(nwbVar.Q1);
                    gk5Var.setExtraTranslationY(-ol.M(14.0f));
                    return;
                }
                return;
        }
    }
}
