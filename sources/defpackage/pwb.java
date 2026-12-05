package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class pwb implements Runnable {
    public final byte a;
    public final cyb b;

    public pwb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        cyb cybVar = this.b;
        switch (b) {
            case 0:
                cybVar.b0 = false;
                int i2 = cybVar.Y;
                int i3 = cybVar.Z;
                jvb jvbVar = cybVar.w;
                int i4 = cybVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        jvbVar.c = i2;
                        lvb.r1(false, false);
                    } else if (i3 == 1) {
                        jvbVar.d = i2;
                        lvb.r1(true, true);
                        cybVar.w0.l1();
                        cybVar.X.setHasChanges(cybVar.V0(cybVar.n));
                        cybVar.r1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        jvbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = lvb.C0(lvb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            jvbVar.k = 4294967296L;
                        } else {
                            jvbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = lvb.C0(lvb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            jvbVar.l = 4294967296L;
                        } else {
                            jvbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = lvb.C0(lvb.He);
                        if (i2 == 0 && C03 != 0) {
                            jvbVar.m = 4294967296L;
                        } else {
                            jvbVar.m = i2;
                        }
                    }
                    lvb.r1(true, false);
                    cybVar.X.setHasChanges(cybVar.V0(cybVar.n));
                    cybVar.r1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        jvbVar.e = i2;
                    } else if (i3 == 1) {
                        jvbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = jvbVar.g;
                        jvbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                cybVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            cybVar.x0.i(0);
                            cybVar.j1();
                        }
                    } else {
                        jvbVar.h = i2;
                    }
                    int i6 = cybVar.Z;
                    if (i6 >= 0) {
                        cybVar.M0[1].b(i6, i2);
                    }
                    lvb.r1(true, true);
                    cybVar.w0.l1();
                    cybVar.X.setHasChanges(cybVar.V0(cybVar.n));
                    cybVar.r1(true);
                }
                int size = cybVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    lwb lwbVar = (lwb) cybVar.k0.get(i7);
                    lwbVar.e(cybVar.getThemedColor(lwbVar.e), false, false);
                }
                cybVar.p0.l1();
                cybVar.w0.l1();
                z81 z81Var = cybVar.c0;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                cybVar.Z = -1;
                return;
            case 1:
                cybVar.presentFragment(c9b.e0(cybVar.getMessagesController().M0(Long.valueOf(-cybVar.L1)), true));
                return;
            case 2:
                cybVar.r1.K(false);
                boolean b2 = cybVar.a.b();
                u89 u89Var = cybVar.P1;
                if (b2) {
                    i = u89Var.e[0];
                } else {
                    i = 0;
                }
                u89Var.L(i);
                u89 u89Var2 = cybVar.P1;
                if (u89Var2 != null) {
                    u89Var2.start();
                }
                cybVar.g1(false);
                cybVar.X0();
                cybVar.n1();
                if (cybVar.k0 != null) {
                    for (int i8 = 0; i8 < cybVar.k0.size(); i8++) {
                        ((lwb) cybVar.k0.get(i8)).e(cybVar.getThemedColor(((lwb) cybVar.k0.get(i8)).e), false, false);
                    }
                }
                if (cybVar.O1) {
                    uxb uxbVar = cybVar.r1;
                    if (uxbVar != null && uxbVar.b()) {
                        cybVar.T1.setVisibility(0);
                        cybVar.T1.a(cybVar.p1);
                    } else {
                        cybVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = cybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        cybVar.R1.cancel();
                    }
                    float f2 = cybVar.q1;
                    if (cybVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    cybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new wwb(cybVar, (byte) 0));
                    cybVar.R1.addListener(new hxb(cybVar, (byte) 5));
                    cybVar.R1.setDuration(250L);
                    cybVar.R1.setInterpolator(j63.f);
                    cybVar.R1.start();
                    return;
                }
                return;
            default:
                if (cybVar.getParentActivity() != null && cybVar.getParentActivity() != null) {
                    boolean z = tla.a;
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    int i9 = tla.Q + 1;
                    tla.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    pk5 pk5Var = new pk5(7, null, cybVar.getParentActivity(), true);
                    pk5Var.setAlpha(0.0f);
                    pk5Var.setVisibility(4);
                    pk5Var.setShowingDuration(4000L);
                    cybVar.m0.addView(pk5Var, j0f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (cybVar.r1.b()) {
                        pk5Var.setText(ag6.M0(2131746554, null));
                    } else {
                        pk5Var.setText(ag6.M0(2131746553, null));
                    }
                    pk5Var.b();
                    pk5Var.c(cybVar.Q1);
                    pk5Var.setExtraTranslationY(-pl.M(14.0f));
                    return;
                }
                return;
        }
    }
}
