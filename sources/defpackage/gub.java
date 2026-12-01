package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class gub implements Runnable {
    public final byte a;
    public final svb b;

    public gub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.b0 = false;
                int i2 = svbVar.Y;
                int i3 = svbVar.Z;
                atb atbVar = svbVar.w;
                int i4 = svbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        atbVar.c = i2;
                        ctb.r1(false, false);
                    } else if (i3 == 1) {
                        atbVar.d = i2;
                        ctb.r1(true, true);
                        svbVar.w0.l1();
                        svbVar.X.setHasChanges(svbVar.U0(svbVar.n));
                        svbVar.q1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        atbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = ctb.C0(ctb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            atbVar.k = 4294967296L;
                        } else {
                            atbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = ctb.C0(ctb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            atbVar.l = 4294967296L;
                        } else {
                            atbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = ctb.C0(ctb.He);
                        if (i2 == 0 && C03 != 0) {
                            atbVar.m = 4294967296L;
                        } else {
                            atbVar.m = i2;
                        }
                    }
                    ctb.r1(true, false);
                    svbVar.X.setHasChanges(svbVar.U0(svbVar.n));
                    svbVar.q1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        atbVar.e = i2;
                    } else if (i3 == 1) {
                        atbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = atbVar.g;
                        atbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                svbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            svbVar.x0.i(0);
                            svbVar.i1();
                        }
                    } else {
                        atbVar.h = i2;
                    }
                    int i6 = svbVar.Z;
                    if (i6 >= 0) {
                        svbVar.M0[1].b(i6, i2);
                    }
                    ctb.r1(true, true);
                    svbVar.w0.l1();
                    svbVar.X.setHasChanges(svbVar.U0(svbVar.n));
                    svbVar.q1(true);
                }
                int size = svbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    cub cubVar = (cub) svbVar.k0.get(i7);
                    cubVar.e(svbVar.getThemedColor(cubVar.e), false, false);
                }
                svbVar.p0.l1();
                svbVar.w0.l1();
                m81 m81Var = svbVar.c0;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                svbVar.Z = -1;
                return;
            case 1:
                svbVar.presentFragment(v6b.d0(svbVar.getMessagesController().M0(Long.valueOf(-svbVar.L1)), true));
                return;
            case 2:
                svbVar.r1.K(false);
                boolean b2 = svbVar.a.b();
                r69 r69Var = svbVar.P1;
                if (b2) {
                    i = r69Var.e[0];
                } else {
                    i = 0;
                }
                r69Var.K(i);
                r69 r69Var2 = svbVar.P1;
                if (r69Var2 != null) {
                    r69Var2.start();
                }
                svbVar.f1(false);
                svbVar.W0();
                svbVar.m1();
                if (svbVar.k0 != null) {
                    for (int i8 = 0; i8 < svbVar.k0.size(); i8++) {
                        ((cub) svbVar.k0.get(i8)).e(svbVar.getThemedColor(((cub) svbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (svbVar.O1) {
                    kvb kvbVar = svbVar.r1;
                    if (kvbVar != null && kvbVar.b()) {
                        svbVar.T1.setVisibility(0);
                        svbVar.T1.a(svbVar.p1);
                    } else {
                        svbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = svbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        svbVar.R1.cancel();
                    }
                    float f2 = svbVar.q1;
                    if (svbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    svbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new mia(svbVar, (byte) 26));
                    svbVar.R1.addListener(new xub(svbVar, (byte) 5));
                    svbVar.R1.setDuration(250L);
                    svbVar.R1.setInterpolator(q53.f);
                    svbVar.R1.start();
                    return;
                }
                return;
            default:
                if (svbVar.getParentActivity() != null && svbVar.getParentActivity() != null) {
                    boolean z = vja.a;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    int i9 = vja.R + 1;
                    vja.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    mj5 mj5Var = new mj5(7, null, svbVar.getParentActivity(), true);
                    mj5Var.setAlpha(0.0f);
                    mj5Var.setVisibility(4);
                    mj5Var.setShowingDuration(4000L);
                    svbVar.m0.addView(mj5Var, uxe.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (svbVar.r1.b()) {
                        mj5Var.setText(ve6.M0(2131746599, null));
                    } else {
                        mj5Var.setText(ve6.M0(2131746598, null));
                    }
                    mj5Var.b();
                    mj5Var.c(svbVar.Q1);
                    mj5Var.setExtraTranslationY(-gl.M(14.0f));
                    return;
                }
                return;
        }
    }
}
