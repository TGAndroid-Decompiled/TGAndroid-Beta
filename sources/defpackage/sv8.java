package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class sv8 extends gp {
    public final byte b;
    public final ProfileActivity c;

    public sv8(ProfileActivity profileActivity, byte b) {
        super("headerShadow", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = profileActivity;
                super("avatarAnimationProgress", (byte) 0);
                return;
            default:
                this.c = profileActivity;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        boolean z;
        boolean z2;
        boolean z3;
        j35 j35Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        woa woaVar;
        int u04;
        int i;
        float f2;
        int N1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.e1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.i6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (f > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z != z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                profileActivity.i6 = f;
                j35Var = ((e) profileActivity).glassEngine;
                j35Var.g();
                if (z3) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                pv8 pv8Var = profileActivity.r;
                if (pv8Var != null && !profileActivity.t2) {
                    Object tag = pv8Var.getTag();
                    if (tag instanceof Integer) {
                        N1 = profileActivity.N1(ave.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0]));
                    } else {
                        N1 = profileActivity.N1(ave.u0(ave.v8, profileActivity.D0), Boolean.TRUE);
                    }
                    pv8Var.setTextColor(en2.f(f, N1, ave.u0(ave.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                qv8 qv8Var = profileActivity.y0;
                if (qv8Var != null) {
                    qv8Var.setActionBarActionMode(f);
                }
                iz8 iz8Var = profileActivity.z0;
                if (iz8Var != null) {
                    iz8Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int i2 = -1;
                if (profileActivity.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = ave.u0(ave.ei, profileActivity.D0);
                }
                int i3 = ave.xj;
                int u05 = ave.u0(i3, profileActivity.D0);
                int U0 = pm.U0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(pm.U0(f, 1.0f, ave.u0(ave.b8, profileActivity.D0), u05));
                }
                if (profileActivity.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = ave.u0(ave.p8, profileActivity.D0);
                }
                int u06 = ave.u0(ave.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(pm.U0(f, 1.0f, u02, u06), false);
                wf7 wf7Var = profileActivity.B6;
                if (wf7Var != null) {
                    u03 = 1090519039;
                } else if (wf7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = ave.u0(ave.Z7, profileActivity.D0);
                }
                int u07 = ave.u0(ave.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(pm.U0(f, 1.0f, u03, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    wf7 wf7Var2 = profileActivity.B6;
                    if (wf7Var2 != null) {
                        int g = wf7Var2.g();
                        boolean o = profileActivity.B6.o(ave.I.o());
                        wf7 wf7Var3 = profileActivity.B6;
                        if (o) {
                            i = wf7Var3.k();
                        } else {
                            i = wf7Var3.i();
                        }
                        int f3 = en2.f(0.4f, g, i);
                        if (ave.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = ave.a(0.1f, f2, f3);
                    } else {
                        u04 = ave.u0(ave.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(pm.U0(f, 1.0f, u04, ave.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    if (profileActivity.B6 == null) {
                        i2 = ave.u0(ave.ji, profileActivity.D0);
                    }
                    profileActivity.L.setColorFilter(pm.U0(f, 1.0f, i2, ave.u0(ave.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(pm.U0(f, 1.0f, ave.u0(ave.ii, profileActivity.D0), ave.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                yw8 yw8Var = profileActivity.s0;
                int i4 = yw8.r;
                ProfileActivity profileActivity3 = yw8Var.n;
                if (profileActivity3.P0) {
                    woaVar = profileActivity3.T0;
                } else if (profileActivity3.R0) {
                    woaVar = profileActivity3.V0;
                } else {
                    woaVar = profileActivity3.X0;
                    if (woaVar == null) {
                        woaVar = null;
                    }
                }
                if (woaVar != null) {
                    if (profileActivity.Q0 || profileActivity.R0 || profileActivity.P0) {
                        profileActivity.l3(0, profileActivity.Q1(), true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                return Float.valueOf(profileActivity.e1);
            default:
                a aVar = (a) obj;
                return Float.valueOf(profileActivity.i6);
        }
    }
}
