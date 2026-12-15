package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class ozb implements Runnable {
    public final byte a;
    public final a1c b;

    public ozb(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        a1c a1cVar = this.b;
        switch (b) {
            case 0:
                a1cVar.b0 = false;
                int i2 = a1cVar.Y;
                int i3 = a1cVar.Z;
                eyb eybVar = a1cVar.w;
                int i4 = a1cVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        eybVar.c = i2;
                        gyb.r1(false, false);
                    } else if (i3 == 1) {
                        eybVar.d = i2;
                        gyb.r1(true, true);
                        a1cVar.w0.m1();
                        a1cVar.X.setHasChanges(a1cVar.W0(a1cVar.n));
                        a1cVar.s1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        eybVar.j = i2;
                    } else if (i3 == 1) {
                        int B0 = gyb.B0(gyb.ze);
                        if (i2 == 0 && B0 != 0) {
                            eybVar.k = 4294967296L;
                        } else {
                            eybVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int B02 = gyb.B0(gyb.Ae);
                        if (i2 == 0 && B02 != 0) {
                            eybVar.l = 4294967296L;
                        } else {
                            eybVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int B03 = gyb.B0(gyb.Be);
                        if (i2 == 0 && B03 != 0) {
                            eybVar.m = 4294967296L;
                        } else {
                            eybVar.m = i2;
                        }
                    }
                    gyb.r1(true, false);
                    a1cVar.X.setHasChanges(a1cVar.W0(a1cVar.n));
                    a1cVar.s1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        eybVar.e = i2;
                    } else if (i3 == 1) {
                        eybVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = eybVar.g;
                        eybVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                a1cVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            a1cVar.x0.i(0);
                            a1cVar.k1();
                        }
                    } else {
                        eybVar.h = i2;
                    }
                    int i6 = a1cVar.Z;
                    if (i6 >= 0) {
                        a1cVar.M0[1].b(i6, i2);
                    }
                    gyb.r1(true, true);
                    a1cVar.w0.m1();
                    a1cVar.X.setHasChanges(a1cVar.W0(a1cVar.n));
                    a1cVar.s1(true);
                }
                int size = a1cVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    kzb kzbVar = (kzb) a1cVar.k0.get(i7);
                    kzbVar.e(a1cVar.getThemedColor(kzbVar.e), false, false);
                }
                a1cVar.p0.m1();
                a1cVar.w0.m1();
                n91 n91Var = a1cVar.c0;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                a1cVar.Z = -1;
                return;
            case 1:
                a1cVar.presentFragment(vbb.f0(a1cVar.getMessagesController().M0(Long.valueOf(-a1cVar.L1)), true));
                return;
            case 2:
                a1cVar.r1.N(false);
                boolean a = a1cVar.a.a();
                gb9 gb9Var = a1cVar.P1;
                if (a) {
                    i = gb9Var.e[0];
                } else {
                    i = 0;
                }
                gb9Var.L(i);
                gb9 gb9Var2 = a1cVar.P1;
                if (gb9Var2 != null) {
                    gb9Var2.start();
                }
                a1cVar.h1(false);
                a1cVar.Y0();
                a1cVar.o1();
                if (a1cVar.k0 != null) {
                    for (int i8 = 0; i8 < a1cVar.k0.size(); i8++) {
                        ((kzb) a1cVar.k0.get(i8)).e(a1cVar.getThemedColor(((kzb) a1cVar.k0.get(i8)).e), false, false);
                    }
                }
                if (a1cVar.O1) {
                    s0c s0cVar = a1cVar.r1;
                    if (s0cVar != null && s0cVar.a()) {
                        a1cVar.T1.setVisibility(0);
                        a1cVar.T1.a(a1cVar.p1);
                    } else {
                        a1cVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = a1cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        a1cVar.R1.cancel();
                    }
                    float f2 = a1cVar.q1;
                    if (a1cVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    a1cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new yjb(a1cVar, (byte) 4));
                    a1cVar.R1.addListener(new f0c(a1cVar, (byte) 5));
                    a1cVar.R1.setDuration(250L);
                    a1cVar.R1.setInterpolator(f73.f);
                    a1cVar.R1.start();
                    return;
                }
                return;
            default:
                if (a1cVar.getParentActivity() != null && a1cVar.getParentActivity() != null) {
                    boolean z = joa.a;
                    SharedPreferences.Editor edit = oj7.e1().edit();
                    int i9 = joa.R + 1;
                    joa.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    ym5 ym5Var = new ym5(7, null, a1cVar.getParentActivity(), true);
                    ym5Var.setAlpha(0.0f);
                    ym5Var.setVisibility(4);
                    ym5Var.setShowingDuration(4000L);
                    a1cVar.m0.addView(ym5Var, l3f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (a1cVar.r1.a()) {
                        ym5Var.setText(ki6.M0(2131746522, null));
                    } else {
                        ym5Var.setText(ki6.M0(2131746521, null));
                    }
                    ym5Var.b();
                    ym5Var.c(a1cVar.Q1);
                    ym5Var.setExtraTranslationY(-bm.M(14.0f));
                    return;
                }
                return;
        }
    }
}
