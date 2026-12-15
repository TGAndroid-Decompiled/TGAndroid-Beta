package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class dzb implements Runnable {
    public final byte a;
    public final p0c b;

    public dzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        p0c p0cVar = this.b;
        switch (b) {
            case 0:
                p0cVar.b0 = false;
                int i2 = p0cVar.Y;
                int i3 = p0cVar.Z;
                txb txbVar = p0cVar.w;
                int i4 = p0cVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        txbVar.c = i2;
                        vxb.r1(false, false);
                    } else if (i3 == 1) {
                        txbVar.d = i2;
                        vxb.r1(true, true);
                        p0cVar.w0.m1();
                        p0cVar.X.setHasChanges(p0cVar.W0(p0cVar.n));
                        p0cVar.s1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        txbVar.j = i2;
                    } else if (i3 == 1) {
                        int B0 = vxb.B0(vxb.ze);
                        if (i2 == 0 && B0 != 0) {
                            txbVar.k = 4294967296L;
                        } else {
                            txbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int B02 = vxb.B0(vxb.Ae);
                        if (i2 == 0 && B02 != 0) {
                            txbVar.l = 4294967296L;
                        } else {
                            txbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int B03 = vxb.B0(vxb.Be);
                        if (i2 == 0 && B03 != 0) {
                            txbVar.m = 4294967296L;
                        } else {
                            txbVar.m = i2;
                        }
                    }
                    vxb.r1(true, false);
                    p0cVar.X.setHasChanges(p0cVar.W0(p0cVar.n));
                    p0cVar.s1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        txbVar.e = i2;
                    } else if (i3 == 1) {
                        txbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = txbVar.g;
                        txbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                p0cVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            p0cVar.x0.i(0);
                            p0cVar.k1();
                        }
                    } else {
                        txbVar.h = i2;
                    }
                    int i6 = p0cVar.Z;
                    if (i6 >= 0) {
                        p0cVar.M0[1].b(i6, i2);
                    }
                    vxb.r1(true, true);
                    p0cVar.w0.m1();
                    p0cVar.X.setHasChanges(p0cVar.W0(p0cVar.n));
                    p0cVar.s1(true);
                }
                int size = p0cVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    zyb zybVar = (zyb) p0cVar.k0.get(i7);
                    zybVar.e(p0cVar.getThemedColor(zybVar.e), false, false);
                }
                p0cVar.p0.m1();
                p0cVar.w0.m1();
                n91 n91Var = p0cVar.c0;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                p0cVar.Z = -1;
                return;
            case 1:
                p0cVar.presentFragment(pbb.f0(p0cVar.getMessagesController().M0(Long.valueOf(-p0cVar.L1)), true));
                return;
            case 2:
                p0cVar.r1.N(false);
                boolean a = p0cVar.a.a();
                ab9 ab9Var = p0cVar.P1;
                if (a) {
                    i = ab9Var.e[0];
                } else {
                    i = 0;
                }
                ab9Var.L(i);
                ab9 ab9Var2 = p0cVar.P1;
                if (ab9Var2 != null) {
                    ab9Var2.start();
                }
                p0cVar.h1(false);
                p0cVar.Y0();
                p0cVar.o1();
                if (p0cVar.k0 != null) {
                    for (int i8 = 0; i8 < p0cVar.k0.size(); i8++) {
                        ((zyb) p0cVar.k0.get(i8)).e(p0cVar.getThemedColor(((zyb) p0cVar.k0.get(i8)).e), false, false);
                    }
                }
                if (p0cVar.O1) {
                    h0c h0cVar = p0cVar.r1;
                    if (h0cVar != null && h0cVar.a()) {
                        p0cVar.T1.setVisibility(0);
                        p0cVar.T1.a(p0cVar.p1);
                    } else {
                        p0cVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = p0cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        p0cVar.R1.cancel();
                    }
                    float f2 = p0cVar.q1;
                    if (p0cVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    p0cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new mjb(p0cVar, (byte) 4));
                    p0cVar.R1.addListener(new uzb(p0cVar, (byte) 5));
                    p0cVar.R1.setDuration(250L);
                    p0cVar.R1.setInterpolator(f73.f);
                    p0cVar.R1.start();
                    return;
                }
                return;
            default:
                if (p0cVar.getParentActivity() != null && p0cVar.getParentActivity() != null) {
                    boolean z = doa.a;
                    SharedPreferences.Editor edit = ij7.e1().edit();
                    int i9 = doa.R + 1;
                    doa.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    tm5 tm5Var = new tm5(7, null, p0cVar.getParentActivity(), true);
                    tm5Var.setAlpha(0.0f);
                    tm5Var.setVisibility(4);
                    tm5Var.setShowingDuration(4000L);
                    p0cVar.m0.addView(tm5Var, x2f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (p0cVar.r1.a()) {
                        tm5Var.setText(fi6.M0(2131746522, null));
                    } else {
                        tm5Var.setText(fi6.M0(2131746521, null));
                    }
                    tm5Var.b();
                    tm5Var.c(p0cVar.Q1);
                    tm5Var.setExtraTranslationY(-bm.M(14.0f));
                    return;
                }
                return;
        }
    }
}
