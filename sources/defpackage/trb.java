package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class trb implements Runnable {
    public final byte a;
    public final ftb b;

    public trb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        ftb ftbVar = this.b;
        switch (b) {
            case 0:
                ftbVar.b0 = false;
                int i2 = ftbVar.Y;
                int i3 = ftbVar.Z;
                nqb nqbVar = ftbVar.w;
                int i4 = ftbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        nqbVar.c = i2;
                        pqb.r1(false, false);
                    } else if (i3 == 1) {
                        nqbVar.d = i2;
                        pqb.r1(true, true);
                        ftbVar.w0.k1();
                        ftbVar.X.setHasChanges(ftbVar.U0(ftbVar.n));
                        ftbVar.q1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        nqbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = pqb.C0(pqb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            nqbVar.k = 4294967296L;
                        } else {
                            nqbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = pqb.C0(pqb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            nqbVar.l = 4294967296L;
                        } else {
                            nqbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = pqb.C0(pqb.He);
                        if (i2 == 0 && C03 != 0) {
                            nqbVar.m = 4294967296L;
                        } else {
                            nqbVar.m = i2;
                        }
                    }
                    pqb.r1(true, false);
                    ftbVar.X.setHasChanges(ftbVar.U0(ftbVar.n));
                    ftbVar.q1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        nqbVar.e = i2;
                    } else if (i3 == 1) {
                        nqbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = nqbVar.g;
                        nqbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                ftbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            ftbVar.x0.i(0);
                            ftbVar.i1();
                        }
                    } else {
                        nqbVar.h = i2;
                    }
                    int i6 = ftbVar.Z;
                    if (i6 >= 0) {
                        ftbVar.M0[1].b(i6, i2);
                    }
                    pqb.r1(true, true);
                    ftbVar.w0.k1();
                    ftbVar.X.setHasChanges(ftbVar.U0(ftbVar.n));
                    ftbVar.q1(true);
                }
                int size = ftbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    prb prbVar = (prb) ftbVar.k0.get(i7);
                    prbVar.e(ftbVar.getThemedColor(prbVar.e), false, false);
                }
                ftbVar.p0.k1();
                ftbVar.w0.k1();
                b81 b81Var = ftbVar.c0;
                if (b81Var != null) {
                    b81Var.invalidate();
                }
                ftbVar.Z = -1;
                return;
            case 1:
                ftbVar.presentFragment(k4b.c0(ftbVar.getMessagesController().M0(Long.valueOf(-ftbVar.L1)), true));
                return;
            case 2:
                ftbVar.r1.w(false);
                boolean a = ftbVar.a.a();
                j49 j49Var = ftbVar.P1;
                if (a) {
                    i = j49Var.e[0];
                } else {
                    i = 0;
                }
                j49Var.K(i);
                j49 j49Var2 = ftbVar.P1;
                if (j49Var2 != null) {
                    j49Var2.start();
                }
                ftbVar.f1(false);
                ftbVar.W0();
                ftbVar.m1();
                if (ftbVar.k0 != null) {
                    for (int i8 = 0; i8 < ftbVar.k0.size(); i8++) {
                        ((prb) ftbVar.k0.get(i8)).e(ftbVar.getThemedColor(((prb) ftbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (ftbVar.O1) {
                    xsb xsbVar = ftbVar.r1;
                    if (xsbVar != null && xsbVar.a()) {
                        ftbVar.T1.setVisibility(0);
                        ftbVar.T1.a(ftbVar.p1);
                    } else {
                        ftbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = ftbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ftbVar.R1.cancel();
                    }
                    float f2 = ftbVar.q1;
                    if (ftbVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    ftbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new hoa(ftbVar, (byte) 22));
                    ftbVar.R1.addListener(new ksb(ftbVar, (byte) 5));
                    ftbVar.R1.setDuration(250L);
                    ftbVar.R1.setInterpolator(t43.f);
                    ftbVar.R1.start();
                    return;
                }
                return;
            default:
                if (ftbVar.getParentActivity() != null && ftbVar.getParentActivity() != null) {
                    boolean z = kha.a;
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    int i9 = kha.R + 1;
                    kha.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    kh5 kh5Var = new kh5(7, null, ftbVar.getParentActivity(), true);
                    kh5Var.setAlpha(0.0f);
                    kh5Var.setVisibility(4);
                    kh5Var.setShowingDuration(4000L);
                    ftbVar.m0.addView(kh5Var, que.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (ftbVar.r1.a()) {
                        kh5Var.setText(sc6.M0(2131746599, null));
                    } else {
                        kh5Var.setText(sc6.M0(2131746598, null));
                    }
                    kh5Var.b();
                    kh5Var.c(ftbVar.Q1);
                    kh5Var.setExtraTranslationY(-gl.M(14.0f));
                    return;
                }
                return;
        }
    }
}
