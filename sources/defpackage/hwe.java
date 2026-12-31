package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class hwe implements Runnable {
    public final byte a;
    public final kxe b;

    public hwe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        kxe kxeVar = this.b;
        switch (b) {
            case 0:
                kxeVar.e0 = false;
                int i2 = kxeVar.b0;
                int i3 = kxeVar.c0;
                yue yueVar = kxeVar.w;
                int i4 = kxeVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        yueVar.c = i2;
                        ave.s1(false, false);
                    } else if (i3 == 1) {
                        yueVar.d = i2;
                        ave.s1(true, true);
                        kxeVar.z0.n1();
                        kxeVar.a0.setHasChanges(kxeVar.d1(kxeVar.n));
                        kxeVar.A1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        yueVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = ave.C0(ave.ze);
                        if (i2 == 0 && C0 != 0) {
                            yueVar.k = 4294967296L;
                        } else {
                            yueVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = ave.C0(ave.Ae);
                        if (i2 == 0 && C02 != 0) {
                            yueVar.l = 4294967296L;
                        } else {
                            yueVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = ave.C0(ave.Be);
                        if (i2 == 0 && C03 != 0) {
                            yueVar.m = 4294967296L;
                        } else {
                            yueVar.m = i2;
                        }
                    }
                    ave.s1(true, false);
                    kxeVar.a0.setHasChanges(kxeVar.d1(kxeVar.n));
                    kxeVar.A1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        yueVar.e = i2;
                    } else if (i3 == 1) {
                        yueVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = yueVar.g;
                        yueVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                kxeVar.A0.s(0);
                            }
                        } else if (i2 != 0) {
                            kxeVar.A0.i(0);
                            kxeVar.s1();
                        }
                    } else {
                        yueVar.h = i2;
                    }
                    int i6 = kxeVar.c0;
                    if (i6 >= 0) {
                        kxeVar.P0[1].b(i6, i2);
                    }
                    ave.s1(true, true);
                    kxeVar.z0.n1();
                    kxeVar.a0.setHasChanges(kxeVar.d1(kxeVar.n));
                    kxeVar.A1(true);
                }
                int size = kxeVar.n0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    dwe dweVar = (dwe) kxeVar.n0.get(i7);
                    dweVar.e(kxeVar.getThemedColor(dweVar.e), false, false);
                }
                kxeVar.s0.n1();
                kxeVar.z0.n1();
                i91 i91Var = kxeVar.f0;
                if (i91Var != null) {
                    i91Var.invalidate();
                }
                kxeVar.c0 = -1;
                return;
            case 1:
                kxeVar.presentFragment(t4b.l0(true, kxeVar.getMessagesController().O0(Long.valueOf(-kxeVar.O1))));
                return;
            case 2:
                kxeVar.u1.i(false);
                boolean a = kxeVar.a.a();
                a79 a79Var = kxeVar.S1;
                if (a) {
                    i = a79Var.e[0];
                } else {
                    i = 0;
                }
                a79Var.L(i);
                a79 a79Var2 = kxeVar.S1;
                if (a79Var2 != null) {
                    a79Var2.start();
                }
                kxeVar.o1(false);
                kxeVar.f1();
                kxeVar.w1();
                if (kxeVar.n0 != null) {
                    for (int i8 = 0; i8 < kxeVar.n0.size(); i8++) {
                        ((dwe) kxeVar.n0.get(i8)).e(kxeVar.getThemedColor(((dwe) kxeVar.n0.get(i8)).e), false, false);
                    }
                }
                if (kxeVar.R1) {
                    gxe gxeVar = kxeVar.u1;
                    if (gxeVar != null && gxeVar.a()) {
                        kxeVar.W1.setVisibility(0);
                        kxeVar.W1.a(kxeVar.s1);
                    } else {
                        kxeVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = kxeVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        kxeVar.U1.cancel();
                    }
                    float f2 = kxeVar.t1;
                    if (kxeVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    kxeVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new fbb(kxeVar, (byte) 7));
                    kxeVar.U1.addListener(new ywe(kxeVar, (byte) 7));
                    kxeVar.U1.setDuration(250L);
                    kxeVar.U1.setInterpolator(t43.f);
                    kxeVar.U1.start();
                    return;
                }
                return;
            default:
                if (kxeVar.getParentActivity() != null && kxeVar.getParentActivity() != null) {
                    boolean z = oia.a;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    int i9 = oia.Q + 1;
                    oia.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    xj5 xj5Var = new xj5(7, null, kxeVar.getParentActivity(), true);
                    xj5Var.setAlpha(0.0f);
                    xj5Var.setVisibility(4);
                    xj5Var.setShowingDuration(4000L);
                    kxeVar.p0.addView(xj5Var, g2i.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (kxeVar.u1.a()) {
                        xj5Var.setText(rf6.M0(2131746411, null));
                    } else {
                        xj5Var.setText(rf6.M0(2131746410, null));
                    }
                    xj5Var.b();
                    xj5Var.c(kxeVar.T1);
                    xj5Var.setExtraTranslationY(-pm.M(14.0f));
                    return;
                }
                return;
        }
    }
}
