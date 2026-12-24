package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class v79 extends tp {
    public final byte b;
    public final ProfileActivity c;

    public v79(ProfileActivity profileActivity, byte b) {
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
        ka5 ka5Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        c5b c5bVar;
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
                ka5Var = ((e) profileActivity).glassEngine;
                ka5Var.g();
                if (z3) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                s79 s79Var = profileActivity.r;
                if (s79Var != null && !profileActivity.t2) {
                    Object tag = s79Var.getTag();
                    if (tag instanceof Integer) {
                        N1 = profileActivity.N1(l8c.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0]));
                    } else {
                        N1 = profileActivity.N1(l8c.u0(l8c.v8, profileActivity.D0), Boolean.TRUE);
                    }
                    s79Var.setTextColor(or2.f(f, N1, l8c.u0(l8c.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                t79 t79Var = profileActivity.y0;
                if (t79Var != null) {
                    t79Var.setActionBarActionMode(f);
                }
                vb9 vb9Var = profileActivity.z0;
                if (vb9Var != null) {
                    vb9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int i2 = -1;
                if (profileActivity.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = l8c.u0(l8c.ei, profileActivity.D0);
                }
                int i3 = l8c.xj;
                int u05 = l8c.u0(i3, profileActivity.D0);
                int U0 = cn.U0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(cn.U0(f, 1.0f, l8c.u0(l8c.b8, profileActivity.D0), u05));
                }
                if (profileActivity.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = l8c.u0(l8c.p8, profileActivity.D0);
                }
                int u06 = l8c.u0(l8c.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(cn.U0(f, 1.0f, u02, u06), false);
                fq7 fq7Var = profileActivity.B6;
                if (fq7Var != null) {
                    u03 = 1090519039;
                } else if (fq7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = l8c.u0(l8c.Z7, profileActivity.D0);
                }
                int u07 = l8c.u0(l8c.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(cn.U0(f, 1.0f, u03, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    fq7 fq7Var2 = profileActivity.B6;
                    if (fq7Var2 != null) {
                        int g = fq7Var2.g();
                        boolean o = profileActivity.B6.o(l8c.I.o());
                        fq7 fq7Var3 = profileActivity.B6;
                        if (o) {
                            i = fq7Var3.k();
                        } else {
                            i = fq7Var3.i();
                        }
                        int f3 = or2.f(0.4f, g, i);
                        if (l8c.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = l8c.a(0.1f, f2, f3);
                    } else {
                        u04 = l8c.u0(l8c.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(cn.U0(f, 1.0f, u04, l8c.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    if (profileActivity.B6 == null) {
                        i2 = l8c.u0(l8c.ji, profileActivity.D0);
                    }
                    profileActivity.L.setColorFilter(cn.U0(f, 1.0f, i2, l8c.u0(l8c.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(cn.U0(f, 1.0f, l8c.u0(l8c.ii, profileActivity.D0), l8c.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                i99 i99Var = profileActivity.s0;
                int i4 = i99.r;
                ProfileActivity profileActivity3 = i99Var.n;
                if (profileActivity3.P0) {
                    c5bVar = profileActivity3.T0;
                } else if (profileActivity3.R0) {
                    c5bVar = profileActivity3.V0;
                } else {
                    c5bVar = profileActivity3.X0;
                    if (c5bVar == null) {
                        c5bVar = null;
                    }
                }
                if (c5bVar != null) {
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
