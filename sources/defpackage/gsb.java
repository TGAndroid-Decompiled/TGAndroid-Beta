package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class gsb implements Runnable {
    public final byte a;
    public final stb b;

    public gsb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        stb stbVar = this.b;
        switch (b) {
            case 0:
                stbVar.b0 = false;
                int i2 = stbVar.Y;
                int i3 = stbVar.Z;
                zqb zqbVar = stbVar.w;
                int i4 = stbVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        zqbVar.c = i2;
                        brb.r1(false, false);
                    } else if (i3 == 1) {
                        zqbVar.d = i2;
                        brb.r1(true, true);
                        stbVar.w0.j1();
                        stbVar.X.setHasChanges(stbVar.V0(stbVar.n));
                        stbVar.r1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        zqbVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = brb.C0(brb.Fe);
                        if (i2 == 0 && C0 != 0) {
                            zqbVar.k = 4294967296L;
                        } else {
                            zqbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = brb.C0(brb.Ge);
                        if (i2 == 0 && C02 != 0) {
                            zqbVar.l = 4294967296L;
                        } else {
                            zqbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = brb.C0(brb.He);
                        if (i2 == 0 && C03 != 0) {
                            zqbVar.m = 4294967296L;
                        } else {
                            zqbVar.m = i2;
                        }
                    }
                    brb.r1(true, false);
                    stbVar.X.setHasChanges(stbVar.V0(stbVar.n));
                    stbVar.r1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        zqbVar.e = i2;
                    } else if (i3 == 1) {
                        zqbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = zqbVar.g;
                        zqbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                stbVar.x0.s(0);
                            }
                        } else if (i2 != 0) {
                            stbVar.x0.i(0);
                            stbVar.j1();
                        }
                    } else {
                        zqbVar.h = i2;
                    }
                    int i6 = stbVar.Z;
                    if (i6 >= 0) {
                        stbVar.M0[1].b(i6, i2);
                    }
                    brb.r1(true, true);
                    stbVar.w0.j1();
                    stbVar.X.setHasChanges(stbVar.V0(stbVar.n));
                    stbVar.r1(true);
                }
                int size = stbVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    csb csbVar = (csb) stbVar.k0.get(i7);
                    csbVar.e(stbVar.getThemedColor(csbVar.e), false, false);
                }
                stbVar.p0.j1();
                stbVar.w0.j1();
                b91 b91Var = stbVar.c0;
                if (b91Var != null) {
                    b91Var.invalidate();
                }
                stbVar.Z = -1;
                return;
            case 1:
                stbVar.presentFragment(q4b.e0(stbVar.getMessagesController().N0(Long.valueOf(-stbVar.L1)), true));
                return;
            case 2:
                stbVar.r1.w(false);
                boolean a = stbVar.a.a();
                q49 q49Var = stbVar.P1;
                if (a) {
                    i = q49Var.e[0];
                } else {
                    i = 0;
                }
                q49Var.K(i);
                q49 q49Var2 = stbVar.P1;
                if (q49Var2 != null) {
                    q49Var2.start();
                }
                stbVar.g1(false);
                stbVar.X0();
                stbVar.n1();
                if (stbVar.k0 != null) {
                    for (int i8 = 0; i8 < stbVar.k0.size(); i8++) {
                        ((csb) stbVar.k0.get(i8)).e(stbVar.getThemedColor(((csb) stbVar.k0.get(i8)).e), false, false);
                    }
                }
                if (stbVar.O1) {
                    ktb ktbVar = stbVar.r1;
                    if (ktbVar != null && ktbVar.a()) {
                        stbVar.T1.setVisibility(0);
                        stbVar.T1.a(stbVar.p1);
                    } else {
                        stbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = stbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        stbVar.R1.cancel();
                    }
                    float f2 = stbVar.q1;
                    if (stbVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    stbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new pia(stbVar, (byte) 24));
                    stbVar.R1.addListener(new xsb(stbVar, (byte) 5));
                    stbVar.R1.setDuration(250L);
                    stbVar.R1.setInterpolator(r53.f);
                    stbVar.R1.start();
                    return;
                }
                return;
            default:
                if (stbVar.getParentActivity() != null && stbVar.getParentActivity() != null) {
                    boolean z = rha.a;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    int i9 = rha.R + 1;
                    rha.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    fi5 fi5Var = new fi5(7, null, stbVar.getParentActivity(), true);
                    fi5Var.setAlpha(0.0f);
                    fi5Var.setVisibility(4);
                    fi5Var.setShowingDuration(4000L);
                    stbVar.m0.addView(fi5Var, dve.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (stbVar.r1.a()) {
                        fi5Var.setText(nd6.M0(2131746575, null));
                    } else {
                        fi5Var.setText(nd6.M0(2131746574, null));
                    }
                    fi5Var.b();
                    fi5Var.c(stbVar.Q1);
                    fi5Var.setExtraTranslationY(-hm.L(14.0f));
                    return;
                }
                return;
        }
    }
}
