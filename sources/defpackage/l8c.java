package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class l8c implements Runnable {
    public final byte a;
    public final y9c b;

    public l8c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.e0 = false;
                int i2 = y9cVar.b0;
                int i3 = y9cVar.c0;
                b7c b7cVar = y9cVar.w;
                int i4 = y9cVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        b7cVar.c = i2;
                        d7c.s1(false, false);
                    } else if (i3 == 1) {
                        b7cVar.d = i2;
                        d7c.s1(true, true);
                        y9cVar.z0.n1();
                        y9cVar.a0.setHasChanges(y9cVar.d1(y9cVar.n));
                        y9cVar.z1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        b7cVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = d7c.C0(d7c.ze);
                        if (i2 == 0 && C0 != 0) {
                            b7cVar.k = 4294967296L;
                        } else {
                            b7cVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = d7c.C0(d7c.Ae);
                        if (i2 == 0 && C02 != 0) {
                            b7cVar.l = 4294967296L;
                        } else {
                            b7cVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = d7c.C0(d7c.Be);
                        if (i2 == 0 && C03 != 0) {
                            b7cVar.m = 4294967296L;
                        } else {
                            b7cVar.m = i2;
                        }
                    }
                    d7c.s1(true, false);
                    y9cVar.a0.setHasChanges(y9cVar.d1(y9cVar.n));
                    y9cVar.z1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        b7cVar.e = i2;
                    } else if (i3 == 1) {
                        b7cVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = b7cVar.g;
                        b7cVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                y9cVar.A0.s(0);
                            }
                        } else if (i2 != 0) {
                            y9cVar.A0.i(0);
                            y9cVar.r1();
                        }
                    } else {
                        b7cVar.h = i2;
                    }
                    int i6 = y9cVar.c0;
                    if (i6 >= 0) {
                        y9cVar.P0[1].b(i6, i2);
                    }
                    d7c.s1(true, true);
                    y9cVar.z0.n1();
                    y9cVar.a0.setHasChanges(y9cVar.d1(y9cVar.n));
                    y9cVar.z1(true);
                }
                int size = y9cVar.n0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    h8c h8cVar = (h8c) y9cVar.n0.get(i7);
                    h8cVar.e(y9cVar.getThemedColor(h8cVar.e), false, false);
                }
                y9cVar.s0.n1();
                y9cVar.z0.n1();
                cb1 cb1Var = y9cVar.f0;
                if (cb1Var != null) {
                    cb1Var.invalidate();
                }
                y9cVar.c0 = -1;
                return;
            case 1:
                y9cVar.presentFragment(mkb.l0(y9cVar.getMessagesController().O0(Long.valueOf(-y9cVar.O1)), true));
                return;
            case 2:
                y9cVar.u1.u(false);
                boolean a = y9cVar.a.a();
                vi9 vi9Var = y9cVar.S1;
                if (a) {
                    i = vi9Var.e[0];
                } else {
                    i = 0;
                }
                vi9Var.L(i);
                vi9 vi9Var2 = y9cVar.S1;
                if (vi9Var2 != null) {
                    vi9Var2.start();
                }
                y9cVar.o1(false);
                y9cVar.f1();
                y9cVar.v1();
                if (y9cVar.n0 != null) {
                    for (int i8 = 0; i8 < y9cVar.n0.size(); i8++) {
                        ((h8c) y9cVar.n0.get(i8)).e(y9cVar.getThemedColor(((h8c) y9cVar.n0.get(i8)).e), false, false);
                    }
                }
                if (y9cVar.R1) {
                    q9c q9cVar = y9cVar.u1;
                    if (q9cVar != null && q9cVar.a()) {
                        y9cVar.W1.setVisibility(0);
                        y9cVar.W1.a(y9cVar.s1);
                    } else {
                        y9cVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = y9cVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        y9cVar.U1.cancel();
                    }
                    float f2 = y9cVar.t1;
                    if (y9cVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    y9cVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new grb(y9cVar, (byte) 7));
                    y9cVar.U1.addListener(new d9c(y9cVar, (byte) 5));
                    y9cVar.U1.setDuration(250L);
                    y9cVar.U1.setInterpolator(k93.f);
                    y9cVar.U1.start();
                    return;
                }
                return;
            default:
                if (y9cVar.getParentActivity() != null && y9cVar.getParentActivity() != null) {
                    boolean z = xwa.a;
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    int i9 = xwa.Q + 1;
                    xwa.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    ts5 ts5Var = new ts5(7, null, y9cVar.getParentActivity(), true);
                    ts5Var.setAlpha(0.0f);
                    ts5Var.setVisibility(4);
                    ts5Var.setShowingDuration(4000L);
                    y9cVar.p0.addView(ts5Var, eff.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (y9cVar.u1.a()) {
                        ts5Var.setText(uo6.M0(2131746444, null));
                    } else {
                        ts5Var.setText(uo6.M0(2131746443, null));
                    }
                    ts5Var.b();
                    ts5Var.c(y9cVar.T1);
                    ts5Var.setExtraTranslationY(-cn.M(14.0f));
                    return;
                }
                return;
        }
    }
}
