package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class s7c implements Runnable {
    public final byte a;
    public final f9c b;

    public s7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        f9c f9cVar = this.b;
        switch (b) {
            case 0:
                f9cVar.e0 = false;
                int i2 = f9cVar.b0;
                int i3 = f9cVar.c0;
                h6c h6cVar = f9cVar.w;
                int i4 = f9cVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        h6cVar.c = i2;
                        j6c.r1(false, false);
                    } else if (i3 == 1) {
                        h6cVar.d = i2;
                        j6c.r1(true, true);
                        f9cVar.z0.m1();
                        f9cVar.a0.setHasChanges(f9cVar.d1(f9cVar.n));
                        f9cVar.z1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        h6cVar.j = i2;
                    } else if (i3 == 1) {
                        int B0 = j6c.B0(j6c.ze);
                        if (i2 == 0 && B0 != 0) {
                            h6cVar.k = 4294967296L;
                        } else {
                            h6cVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int B02 = j6c.B0(j6c.Ae);
                        if (i2 == 0 && B02 != 0) {
                            h6cVar.l = 4294967296L;
                        } else {
                            h6cVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int B03 = j6c.B0(j6c.Be);
                        if (i2 == 0 && B03 != 0) {
                            h6cVar.m = 4294967296L;
                        } else {
                            h6cVar.m = i2;
                        }
                    }
                    j6c.r1(true, false);
                    f9cVar.a0.setHasChanges(f9cVar.d1(f9cVar.n));
                    f9cVar.z1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        h6cVar.e = i2;
                    } else if (i3 == 1) {
                        h6cVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = h6cVar.g;
                        h6cVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                f9cVar.A0.s(0);
                            }
                        } else if (i2 != 0) {
                            f9cVar.A0.i(0);
                            f9cVar.r1();
                        }
                    } else {
                        h6cVar.h = i2;
                    }
                    int i6 = f9cVar.c0;
                    if (i6 >= 0) {
                        f9cVar.P0[1].b(i6, i2);
                    }
                    j6c.r1(true, true);
                    f9cVar.z0.m1();
                    f9cVar.a0.setHasChanges(f9cVar.d1(f9cVar.n));
                    f9cVar.z1(true);
                }
                int size = f9cVar.n0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    o7c o7cVar = (o7c) f9cVar.n0.get(i7);
                    o7cVar.e(f9cVar.getThemedColor(o7cVar.e), false, false);
                }
                f9cVar.s0.m1();
                f9cVar.z0.m1();
                ea1 ea1Var = f9cVar.f0;
                if (ea1Var != null) {
                    ea1Var.invalidate();
                }
                f9cVar.c0 = -1;
                return;
            case 1:
                f9cVar.presentFragment(njb.l0(f9cVar.getMessagesController().M0(Long.valueOf(-f9cVar.O1)), true));
                return;
            case 2:
                f9cVar.u1.m(false);
                boolean a = f9cVar.a.a();
                bi9 bi9Var = f9cVar.S1;
                if (a) {
                    i = bi9Var.e[0];
                } else {
                    i = 0;
                }
                bi9Var.L(i);
                bi9 bi9Var2 = f9cVar.S1;
                if (bi9Var2 != null) {
                    bi9Var2.start();
                }
                f9cVar.o1(false);
                f9cVar.f1();
                f9cVar.v1();
                if (f9cVar.n0 != null) {
                    for (int i8 = 0; i8 < f9cVar.n0.size(); i8++) {
                        ((o7c) f9cVar.n0.get(i8)).e(f9cVar.getThemedColor(((o7c) f9cVar.n0.get(i8)).e), false, false);
                    }
                }
                if (f9cVar.R1) {
                    x8c x8cVar = f9cVar.u1;
                    if (x8cVar != null && x8cVar.a()) {
                        f9cVar.W1.setVisibility(0);
                        f9cVar.W1.a(f9cVar.s1);
                    } else {
                        f9cVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = f9cVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        f9cVar.U1.cancel();
                    }
                    float f2 = f9cVar.t1;
                    if (f9cVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    f9cVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new grb(f9cVar, (byte) 5));
                    f9cVar.U1.addListener(new k8c(f9cVar, (byte) 5));
                    f9cVar.U1.setDuration(250L);
                    f9cVar.U1.setInterpolator(i83.f);
                    f9cVar.U1.start();
                    return;
                }
                return;
            default:
                if (f9cVar.getParentActivity() != null && f9cVar.getParentActivity() != null) {
                    boolean z = hwa.a;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    int i9 = hwa.R + 1;
                    hwa.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    qr5 qr5Var = new qr5(7, null, f9cVar.getParentActivity(), true);
                    qr5Var.setAlpha(0.0f);
                    qr5Var.setVisibility(4);
                    qr5Var.setShowingDuration(4000L);
                    f9cVar.p0.addView(qr5Var, zdf.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (f9cVar.u1.a()) {
                        qr5Var.setText(on6.M0(2131746486, null));
                    } else {
                        qr5Var.setText(on6.M0(2131746485, null));
                    }
                    qr5Var.b();
                    qr5Var.c(f9cVar.T1);
                    qr5Var.setExtraTranslationY(-cm.M(14.0f));
                    return;
                }
                return;
        }
    }
}
