package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class iub implements Runnable {
    public final byte a;
    public final uvb b;

    public iub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                uvbVar.b0 = false;
                int i2 = uvbVar.Y;
                int i3 = uvbVar.Z;
                ctb ctbVar = uvbVar.w;
                int i4 = uvbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        ctbVar.c = i2;
                        etb.r1(false, false);
                    } else if (i3 == 1) {
                        ctbVar.d = i2;
                        etb.r1(true, true);
                        uvbVar.w0.l1();
                        uvbVar.X.setHasChanges(uvbVar.V0(uvbVar.n));
                        uvbVar.r1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        ctbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = etb.C0(etb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            ctbVar.k = 4294967296L;
                        } else {
                            ctbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = etb.C0(etb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            ctbVar.l = 4294967296L;
                        } else {
                            ctbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = etb.C0(etb.He);
                        if (i2 == 0 && C03 != 0) {
                            ctbVar.m = 4294967296L;
                        } else {
                            ctbVar.m = i2;
                        }
                    }
                    etb.r1(true, false);
                    uvbVar.X.setHasChanges(uvbVar.V0(uvbVar.n));
                    uvbVar.r1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        ctbVar.e = i2;
                    } else if (i3 == 1) {
                        ctbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = ctbVar.g;
                        ctbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                uvbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            uvbVar.x0.i(0);
                            uvbVar.j1();
                        }
                    } else {
                        ctbVar.h = i2;
                    }
                    int i6 = uvbVar.Z;
                    if (i6 >= 0) {
                        uvbVar.M0[1].b(i6, i2);
                    }
                    etb.r1(true, true);
                    uvbVar.w0.l1();
                    uvbVar.X.setHasChanges(uvbVar.V0(uvbVar.n));
                    uvbVar.r1(true);
                }
                int size = uvbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    eub eubVar = (eub) uvbVar.k0.get(i7);
                    eubVar.e(uvbVar.getThemedColor(eubVar.e), false, false);
                }
                uvbVar.p0.l1();
                uvbVar.w0.l1();
                m81 m81Var = uvbVar.c0;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                uvbVar.Z = -1;
                return;
            case 1:
                uvbVar.presentFragment(w6b.e0(uvbVar.getMessagesController().M0(Long.valueOf(-uvbVar.L1)), true));
                return;
            case 2:
                uvbVar.r1.K(false);
                boolean b2 = uvbVar.a.b();
                t69 t69Var = uvbVar.P1;
                if (b2) {
                    i = t69Var.e[0];
                } else {
                    i = 0;
                }
                t69Var.K(i);
                t69 t69Var2 = uvbVar.P1;
                if (t69Var2 != null) {
                    t69Var2.start();
                }
                uvbVar.g1(false);
                uvbVar.X0();
                uvbVar.n1();
                if (uvbVar.k0 != null) {
                    for (int i8 = 0; i8 < uvbVar.k0.size(); i8++) {
                        ((eub) uvbVar.k0.get(i8)).e(uvbVar.getThemedColor(((eub) uvbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (uvbVar.O1) {
                    mvb mvbVar = uvbVar.r1;
                    if (mvbVar != null && mvbVar.b()) {
                        uvbVar.T1.setVisibility(0);
                        uvbVar.T1.a(uvbVar.p1);
                    } else {
                        uvbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = uvbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        uvbVar.R1.cancel();
                    }
                    float f2 = uvbVar.q1;
                    if (uvbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    uvbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new nia(uvbVar, (byte) 26));
                    uvbVar.R1.addListener(new zub(uvbVar, (byte) 5));
                    uvbVar.R1.setDuration(250L);
                    uvbVar.R1.setInterpolator(q53.f);
                    uvbVar.R1.start();
                    return;
                }
                return;
            default:
                if (uvbVar.getParentActivity() != null && uvbVar.getParentActivity() != null) {
                    boolean z = wja.a;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    int i9 = wja.R + 1;
                    wja.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    lj5 lj5Var = new lj5(7, null, uvbVar.getParentActivity(), true);
                    lj5Var.setAlpha(0.0f);
                    lj5Var.setVisibility(4);
                    lj5Var.setShowingDuration(4000L);
                    uvbVar.m0.addView(lj5Var, vxe.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (uvbVar.r1.b()) {
                        lj5Var.setText(ue6.M0(2131746594, null));
                    } else {
                        lj5Var.setText(ue6.M0(2131746593, null));
                    }
                    lj5Var.b();
                    lj5Var.c(uvbVar.Q1);
                    lj5Var.setExtraTranslationY(-gl.M(14.0f));
                    return;
                }
                return;
        }
    }
}
