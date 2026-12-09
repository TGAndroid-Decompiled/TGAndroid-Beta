package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class rxb implements Runnable {
    public final byte a;
    public final dzb b;

    public rxb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        dzb dzbVar = this.b;
        switch (b) {
            case 0:
                dzbVar.b0 = false;
                int i2 = dzbVar.Y;
                int i3 = dzbVar.Z;
                lwb lwbVar = dzbVar.w;
                int i4 = dzbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        lwbVar.c = i2;
                        nwb.t1(false, false);
                    } else if (i3 == 1) {
                        lwbVar.d = i2;
                        nwb.t1(true, true);
                        dzbVar.w0.m1();
                        dzbVar.X.setHasChanges(dzbVar.V0(dzbVar.n));
                        dzbVar.r1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        lwbVar.j = i2;
                    } else if (i3 == 1) {
                        int D0 = nwb.D0(nwb.Fe);
                        if (i2 == 0 && D0 != 0) {
                            lwbVar.k = 4294967296L;
                        } else {
                            lwbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int D02 = nwb.D0(nwb.Ge);
                        if (i2 == 0 && D02 != 0) {
                            lwbVar.l = 4294967296L;
                        } else {
                            lwbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int D03 = nwb.D0(nwb.He);
                        if (i2 == 0 && D03 != 0) {
                            lwbVar.m = 4294967296L;
                        } else {
                            lwbVar.m = i2;
                        }
                    }
                    nwb.t1(true, false);
                    dzbVar.X.setHasChanges(dzbVar.V0(dzbVar.n));
                    dzbVar.r1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        lwbVar.e = i2;
                    } else if (i3 == 1) {
                        lwbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = lwbVar.g;
                        lwbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                dzbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            dzbVar.x0.i(0);
                            dzbVar.j1();
                        }
                    } else {
                        lwbVar.h = i2;
                    }
                    int i6 = dzbVar.Z;
                    if (i6 >= 0) {
                        dzbVar.M0[1].b(i6, i2);
                    }
                    nwb.t1(true, true);
                    dzbVar.w0.m1();
                    dzbVar.X.setHasChanges(dzbVar.V0(dzbVar.n));
                    dzbVar.r1(true);
                }
                int size = dzbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    nxb nxbVar = (nxb) dzbVar.k0.get(i7);
                    nxbVar.e(dzbVar.getThemedColor(nxbVar.e), false, false);
                }
                dzbVar.p0.m1();
                dzbVar.w0.m1();
                k91 k91Var = dzbVar.c0;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                dzbVar.Z = -1;
                return;
            case 1:
                dzbVar.presentFragment(hab.e0(dzbVar.getMessagesController().M0(Long.valueOf(-dzbVar.L1)), true));
                return;
            case 2:
                dzbVar.r1.C(false);
                boolean b2 = dzbVar.a.b();
                ia9 ia9Var = dzbVar.P1;
                if (b2) {
                    i = ia9Var.e[0];
                } else {
                    i = 0;
                }
                ia9Var.L(i);
                ia9 ia9Var2 = dzbVar.P1;
                if (ia9Var2 != null) {
                    ia9Var2.start();
                }
                dzbVar.g1(false);
                dzbVar.X0();
                dzbVar.n1();
                if (dzbVar.k0 != null) {
                    for (int i8 = 0; i8 < dzbVar.k0.size(); i8++) {
                        ((nxb) dzbVar.k0.get(i8)).e(dzbVar.getThemedColor(((nxb) dzbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (dzbVar.O1) {
                    vyb vybVar = dzbVar.r1;
                    if (vybVar != null && vybVar.b()) {
                        dzbVar.T1.setVisibility(0);
                        dzbVar.T1.a(dzbVar.p1);
                    } else {
                        dzbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = dzbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        dzbVar.R1.cancel();
                    }
                    float f2 = dzbVar.q1;
                    if (dzbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    dzbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new whb(dzbVar, (byte) 4));
                    dzbVar.R1.addListener(new iyb(dzbVar, (byte) 5));
                    dzbVar.R1.setDuration(250L);
                    dzbVar.R1.setInterpolator(t63.f);
                    dzbVar.R1.start();
                    return;
                }
                return;
            default:
                if (dzbVar.getParentActivity() != null && dzbVar.getParentActivity() != null) {
                    boolean z = bna.a;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    int i9 = bna.R + 1;
                    bna.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    zl5 zl5Var = new zl5(7, null, dzbVar.getParentActivity(), true);
                    zl5Var.setAlpha(0.0f);
                    zl5Var.setVisibility(4);
                    zl5Var.setShowingDuration(4000L);
                    dzbVar.m0.addView(zl5Var, k1f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (dzbVar.r1.b()) {
                        zl5Var.setText(kh6.M0(2131746546, null));
                    } else {
                        zl5Var.setText(kh6.M0(2131746545, null));
                    }
                    zl5Var.b();
                    zl5Var.c(dzbVar.Q1);
                    zl5Var.setExtraTranslationY(-bm.M(14.0f));
                    return;
                }
                return;
        }
    }
}
