package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class t09 extends ep {
    public final byte b;
    public final ProfileActivity c;

    public t09(ProfileActivity profileActivity, byte b) {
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
        d65 d65Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        nva nvaVar;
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
                d65Var = ((e) profileActivity).glassEngine;
                d65Var.g();
                if (z3) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                q09 q09Var = profileActivity.r;
                if (q09Var != null && !profileActivity.t2) {
                    Object tag = q09Var.getTag();
                    if (tag instanceof Integer) {
                        N1 = profileActivity.N1(yle.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0]));
                    } else {
                        N1 = profileActivity.N1(yle.u0(yle.v8, profileActivity.D0), Boolean.TRUE);
                    }
                    q09Var.setTextColor(so2.f(f, N1, yle.u0(yle.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                r09 r09Var = profileActivity.y0;
                if (r09Var != null) {
                    r09Var.setActionBarActionMode(f);
                }
                o49 o49Var = profileActivity.z0;
                if (o49Var != null) {
                    o49Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int i2 = -1;
                if (profileActivity.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = yle.u0(yle.ei, profileActivity.D0);
                }
                int i3 = yle.xj;
                int u05 = yle.u0(i3, profileActivity.D0);
                int U0 = nm.U0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(nm.U0(f, 1.0f, yle.u0(yle.b8, profileActivity.D0), u05));
                }
                if (profileActivity.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = yle.u0(yle.p8, profileActivity.D0);
                }
                int u06 = yle.u0(yle.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.M(nm.U0(f, 1.0f, u02, u06), false);
                ck7 ck7Var = profileActivity.B6;
                if (ck7Var != null) {
                    u03 = 1090519039;
                } else if (ck7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = yle.u0(yle.Z7, profileActivity.D0);
                }
                int u07 = yle.u0(yle.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.L(nm.U0(f, 1.0f, u03, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    ck7 ck7Var2 = profileActivity.B6;
                    if (ck7Var2 != null) {
                        int g = ck7Var2.g();
                        boolean o = profileActivity.B6.o(yle.I.o());
                        ck7 ck7Var3 = profileActivity.B6;
                        if (o) {
                            i = ck7Var3.k();
                        } else {
                            i = ck7Var3.i();
                        }
                        int f3 = so2.f(0.4f, g, i);
                        if (yle.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = yle.a(0.1f, f2, f3);
                    } else {
                        u04 = yle.u0(yle.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(nm.U0(f, 1.0f, u04, yle.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    if (profileActivity.B6 == null) {
                        i2 = yle.u0(yle.ji, profileActivity.D0);
                    }
                    profileActivity.L.setColorFilter(nm.U0(f, 1.0f, i2, yle.u0(yle.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(nm.U0(f, 1.0f, yle.u0(yle.ii, profileActivity.D0), yle.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                b29 b29Var = profileActivity.s0;
                int i4 = b29.r;
                ProfileActivity profileActivity3 = b29Var.n;
                if (profileActivity3.P0) {
                    nvaVar = profileActivity3.T0;
                } else if (profileActivity3.R0) {
                    nvaVar = profileActivity3.V0;
                } else {
                    nvaVar = profileActivity3.X0;
                    if (nvaVar == null) {
                        nvaVar = null;
                    }
                }
                if (nvaVar != null) {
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
