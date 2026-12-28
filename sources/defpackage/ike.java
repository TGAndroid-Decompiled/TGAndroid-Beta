package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class ike implements Runnable {
    public final byte a;
    public final ple b;

    public ike(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        ple pleVar = this.b;
        switch (b) {
            case 0:
                pleVar.e0 = false;
                int i2 = pleVar.b0;
                int i3 = pleVar.c0;
                yie yieVar = pleVar.w;
                int i4 = pleVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        yieVar.c = i2;
                        aje.s1(false, false);
                    } else if (i3 == 1) {
                        yieVar.d = i2;
                        aje.s1(true, true);
                        pleVar.z0.n1();
                        pleVar.a0.setHasChanges(pleVar.d1(pleVar.n));
                        pleVar.z1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        yieVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = aje.C0(aje.ze);
                        if (i2 == 0 && C0 != 0) {
                            yieVar.k = 4294967296L;
                        } else {
                            yieVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = aje.C0(aje.Ae);
                        if (i2 == 0 && C02 != 0) {
                            yieVar.l = 4294967296L;
                        } else {
                            yieVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = aje.C0(aje.Be);
                        if (i2 == 0 && C03 != 0) {
                            yieVar.m = 4294967296L;
                        } else {
                            yieVar.m = i2;
                        }
                    }
                    aje.s1(true, false);
                    pleVar.a0.setHasChanges(pleVar.d1(pleVar.n));
                    pleVar.z1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        yieVar.e = i2;
                    } else if (i3 == 1) {
                        yieVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = yieVar.g;
                        yieVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                pleVar.A0.s(0);
                            }
                        } else if (i2 != 0) {
                            pleVar.A0.i(0);
                            pleVar.r1();
                        }
                    } else {
                        yieVar.h = i2;
                    }
                    int i6 = pleVar.c0;
                    if (i6 >= 0) {
                        pleVar.P0[1].b(i6, i2);
                    }
                    aje.s1(true, true);
                    pleVar.z0.n1();
                    pleVar.a0.setHasChanges(pleVar.d1(pleVar.n));
                    pleVar.z1(true);
                }
                int size = pleVar.n0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    eke ekeVar = (eke) pleVar.n0.get(i7);
                    ekeVar.e(pleVar.getThemedColor(ekeVar.e), false, false);
                }
                pleVar.s0.n1();
                pleVar.z0.n1();
                t91 t91Var = pleVar.f0;
                if (t91Var != null) {
                    t91Var.invalidate();
                }
                pleVar.c0 = -1;
                return;
            case 1:
                pleVar.presentFragment(z9b.m0(pleVar.getMessagesController().O0(Long.valueOf(-pleVar.O1)), true));
                return;
            case 2:
                pleVar.u1.t(false);
                boolean a = pleVar.a.a();
                pa9 pa9Var = pleVar.S1;
                if (a) {
                    i = pa9Var.e[0];
                } else {
                    i = 0;
                }
                pa9Var.L(i);
                pa9 pa9Var2 = pleVar.S1;
                if (pa9Var2 != null) {
                    pa9Var2.start();
                }
                pleVar.o1(false);
                pleVar.f1();
                pleVar.v1();
                if (pleVar.n0 != null) {
                    for (int i8 = 0; i8 < pleVar.n0.size(); i8++) {
                        ((eke) pleVar.n0.get(i8)).e(pleVar.getThemedColor(((eke) pleVar.n0.get(i8)).e), false, false);
                    }
                }
                if (pleVar.R1) {
                    ile ileVar = pleVar.u1;
                    if (ileVar != null && ileVar.a()) {
                        pleVar.W1.setVisibility(0);
                        pleVar.W1.a(pleVar.s1);
                    } else {
                        pleVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = pleVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        pleVar.U1.cancel();
                    }
                    float f2 = pleVar.t1;
                    if (pleVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    pleVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new ogb(pleVar, (byte) 7));
                    pleVar.U1.addListener(new zke(pleVar, (byte) 7));
                    pleVar.U1.setDuration(250L);
                    pleVar.U1.setInterpolator(h63.f);
                    pleVar.U1.start();
                    return;
                }
                return;
            default:
                if (pleVar.getParentActivity() != null && pleVar.getParentActivity() != null) {
                    boolean z = fna.a;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    int i9 = fna.Q + 1;
                    fna.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    zm5 zm5Var = new zm5(7, null, pleVar.getParentActivity(), true);
                    zm5Var.setAlpha(0.0f);
                    zm5Var.setVisibility(4);
                    zm5Var.setShowingDuration(4000L);
                    pleVar.p0.addView(zm5Var, nqh.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (pleVar.u1.a()) {
                        zm5Var.setText(ki6.M0(2131746444, null));
                    } else {
                        zm5Var.setText(ki6.M0(2131746443, null));
                    }
                    zm5Var.b();
                    zm5Var.c(pleVar.T1);
                    zm5Var.setExtraTranslationY(-nm.M(14.0f));
                    return;
                }
                return;
        }
    }
}
