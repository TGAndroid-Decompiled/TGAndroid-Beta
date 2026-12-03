package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class avb implements Runnable {
    public final byte a;
    public final mwb b;

    public avb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.b0 = false;
                int i2 = mwbVar.Y;
                int i3 = mwbVar.Z;
                utb utbVar = mwbVar.w;
                int i4 = mwbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        utbVar.c = i2;
                        wtb.r1(false, false);
                    } else if (i3 == 1) {
                        utbVar.d = i2;
                        wtb.r1(true, true);
                        mwbVar.w0.m1();
                        mwbVar.X.setHasChanges(mwbVar.V0(mwbVar.n));
                        mwbVar.r1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        utbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = wtb.C0(wtb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            utbVar.k = 4294967296L;
                        } else {
                            utbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = wtb.C0(wtb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            utbVar.l = 4294967296L;
                        } else {
                            utbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = wtb.C0(wtb.He);
                        if (i2 == 0 && C03 != 0) {
                            utbVar.m = 4294967296L;
                        } else {
                            utbVar.m = i2;
                        }
                    }
                    wtb.r1(true, false);
                    mwbVar.X.setHasChanges(mwbVar.V0(mwbVar.n));
                    mwbVar.r1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        utbVar.e = i2;
                    } else if (i3 == 1) {
                        utbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = utbVar.g;
                        utbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                mwbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            mwbVar.x0.i(0);
                            mwbVar.j1();
                        }
                    } else {
                        utbVar.h = i2;
                    }
                    int i6 = mwbVar.Z;
                    if (i6 >= 0) {
                        mwbVar.M0[1].b(i6, i2);
                    }
                    wtb.r1(true, true);
                    mwbVar.w0.m1();
                    mwbVar.X.setHasChanges(mwbVar.V0(mwbVar.n));
                    mwbVar.r1(true);
                }
                int size = mwbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    wub wubVar = (wub) mwbVar.k0.get(i7);
                    wubVar.e(mwbVar.getThemedColor(wubVar.e), false, false);
                }
                mwbVar.p0.m1();
                mwbVar.w0.m1();
                y81 y81Var = mwbVar.c0;
                if (y81Var != null) {
                    y81Var.invalidate();
                }
                mwbVar.Z = -1;
                return;
            case 1:
                mwbVar.presentFragment(o7b.e0(mwbVar.getMessagesController().M0(Long.valueOf(-mwbVar.L1)), true));
                return;
            case 2:
                mwbVar.r1.E(false);
                boolean b2 = mwbVar.a.b();
                k79 k79Var = mwbVar.P1;
                if (b2) {
                    i = k79Var.e[0];
                } else {
                    i = 0;
                }
                k79Var.L(i);
                k79 k79Var2 = mwbVar.P1;
                if (k79Var2 != null) {
                    k79Var2.start();
                }
                mwbVar.g1(false);
                mwbVar.X0();
                mwbVar.n1();
                if (mwbVar.k0 != null) {
                    for (int i8 = 0; i8 < mwbVar.k0.size(); i8++) {
                        ((wub) mwbVar.k0.get(i8)).e(mwbVar.getThemedColor(((wub) mwbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (mwbVar.O1) {
                    ewb ewbVar = mwbVar.r1;
                    if (ewbVar != null && ewbVar.b()) {
                        mwbVar.T1.setVisibility(0);
                        mwbVar.T1.a(mwbVar.p1);
                    } else {
                        mwbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = mwbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        mwbVar.R1.cancel();
                    }
                    float f2 = mwbVar.q1;
                    if (mwbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    mwbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new cja(mwbVar, (byte) 26));
                    mwbVar.R1.addListener(new rvb(mwbVar, (byte) 5));
                    mwbVar.R1.setDuration(250L);
                    mwbVar.R1.setInterpolator(j63.f);
                    mwbVar.R1.start();
                    return;
                }
                return;
            default:
                if (mwbVar.getParentActivity() != null && mwbVar.getParentActivity() != null) {
                    boolean z = lka.a;
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    int i9 = lka.Q + 1;
                    lka.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    fk5 fk5Var = new fk5(7, null, mwbVar.getParentActivity(), true);
                    fk5Var.setAlpha(0.0f);
                    fk5Var.setVisibility(4);
                    fk5Var.setShowingDuration(4000L);
                    mwbVar.m0.addView(fk5Var, sye.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (mwbVar.r1.b()) {
                        fk5Var.setText(of6.M0(2131746594, null));
                    } else {
                        fk5Var.setText(of6.M0(2131746593, null));
                    }
                    fk5Var.b();
                    fk5Var.c(mwbVar.Q1);
                    fk5Var.setExtraTranslationY(-ol.M(14.0f));
                    return;
                }
                return;
        }
    }
}
