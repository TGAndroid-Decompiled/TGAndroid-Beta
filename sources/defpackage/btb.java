package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class btb implements Runnable {
    public final byte a;
    public final nub b;

    public btb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.b0 = false;
                int i2 = nubVar.Y;
                int i3 = nubVar.Z;
                vrb vrbVar = nubVar.w;
                int i4 = nubVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        vrbVar.c = i2;
                        xrb.r1(false, false);
                    } else if (i3 == 1) {
                        vrbVar.d = i2;
                        xrb.r1(true, true);
                        nubVar.w0.k1();
                        nubVar.X.setHasChanges(nubVar.U0(nubVar.n));
                        nubVar.q1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        vrbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = xrb.C0(xrb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            vrbVar.k = 4294967296L;
                        } else {
                            vrbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = xrb.C0(xrb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            vrbVar.l = 4294967296L;
                        } else {
                            vrbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = xrb.C0(xrb.He);
                        if (i2 == 0 && C03 != 0) {
                            vrbVar.m = 4294967296L;
                        } else {
                            vrbVar.m = i2;
                        }
                    }
                    xrb.r1(true, false);
                    nubVar.X.setHasChanges(nubVar.U0(nubVar.n));
                    nubVar.q1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        vrbVar.e = i2;
                    } else if (i3 == 1) {
                        vrbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = vrbVar.g;
                        vrbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                nubVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            nubVar.x0.i(0);
                            nubVar.i1();
                        }
                    } else {
                        vrbVar.h = i2;
                    }
                    int i6 = nubVar.Z;
                    if (i6 >= 0) {
                        nubVar.M0[1].b(i6, i2);
                    }
                    xrb.r1(true, true);
                    nubVar.w0.k1();
                    nubVar.X.setHasChanges(nubVar.U0(nubVar.n));
                    nubVar.q1(true);
                }
                int size = nubVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    xsb xsbVar = (xsb) nubVar.k0.get(i7);
                    xsbVar.e(nubVar.getThemedColor(xsbVar.e), false, false);
                }
                nubVar.p0.k1();
                nubVar.w0.k1();
                b81 b81Var = nubVar.c0;
                if (b81Var != null) {
                    b81Var.invalidate();
                }
                nubVar.Z = -1;
                return;
            case 1:
                nubVar.presentFragment(q5b.d0(nubVar.getMessagesController().M0(Long.valueOf(-nubVar.L1)), true));
                return;
            case 2:
                nubVar.r1.w(false);
                boolean a = nubVar.a.a();
                p59 p59Var = nubVar.P1;
                if (a) {
                    i = p59Var.e[0];
                } else {
                    i = 0;
                }
                p59Var.K(i);
                p59 p59Var2 = nubVar.P1;
                if (p59Var2 != null) {
                    p59Var2.start();
                }
                nubVar.f1(false);
                nubVar.W0();
                nubVar.m1();
                if (nubVar.k0 != null) {
                    for (int i8 = 0; i8 < nubVar.k0.size(); i8++) {
                        ((xsb) nubVar.k0.get(i8)).e(nubVar.getThemedColor(((xsb) nubVar.k0.get(i8)).e), false, false);
                    }
                }
                if (nubVar.O1) {
                    fub fubVar = nubVar.r1;
                    if (fubVar != null && fubVar.a()) {
                        nubVar.T1.setVisibility(0);
                        nubVar.T1.a(nubVar.p1);
                    } else {
                        nubVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = nubVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nubVar.R1.cancel();
                    }
                    float f2 = nubVar.q1;
                    if (nubVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    nubVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new opa(nubVar, (byte) 22));
                    nubVar.R1.addListener(new stb(nubVar, (byte) 5));
                    nubVar.R1.setDuration(250L);
                    nubVar.R1.setInterpolator(v43.f);
                    nubVar.R1.start();
                    return;
                }
                return;
            default:
                if (nubVar.getParentActivity() != null && nubVar.getParentActivity() != null) {
                    boolean z = qia.a;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    int i9 = qia.R + 1;
                    qia.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    oi5 oi5Var = new oi5(7, null, nubVar.getParentActivity(), true);
                    oi5Var.setAlpha(0.0f);
                    oi5Var.setVisibility(4);
                    oi5Var.setShowingDuration(4000L);
                    nubVar.m0.addView(oi5Var, rwe.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (nubVar.r1.a()) {
                        oi5Var.setText(xd6.M0(2131746599, null));
                    } else {
                        oi5Var.setText(xd6.M0(2131746598, null));
                    }
                    oi5Var.b();
                    oi5Var.c(nubVar.Q1);
                    oi5Var.setExtraTranslationY(-hl.M(14.0f));
                    return;
                }
                return;
        }
    }
}
