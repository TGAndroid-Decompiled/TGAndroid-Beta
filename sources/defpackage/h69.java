package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class h69 extends to {
    public final byte b;
    public final ProfileActivity c;

    public h69(ProfileActivity profileActivity, byte b) {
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
    public final void b(Object obj, float f) {
        boolean z;
        boolean z2;
        boolean z3;
        b95 b95Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        g3b g3bVar;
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
                if (profileActivity.q6 > 0.0f) {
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
                profileActivity.q6 = f;
                b95Var = ((e) profileActivity).glassEngine;
                b95Var.g();
                if (z3) {
                    profileActivity.U1();
                }
                profileActivity.k4();
                profileActivity.l4();
                f69 f69Var = profileActivity.r;
                if (f69Var != null && !profileActivity.t2) {
                    Object tag = f69Var.getTag();
                    if (tag instanceof Integer) {
                        N1 = profileActivity.N1(j6c.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0]));
                    } else {
                        N1 = profileActivity.N1(j6c.u0(j6c.v8, profileActivity.D0), Boolean.TRUE);
                    }
                    f69Var.setTextColor(lq2.f(f, N1, j6c.u0(j6c.yj, profileActivity.D0)));
                }
                profileActivity.n4();
                g69 g69Var = profileActivity.y0;
                if (g69Var != null) {
                    g69Var.setActionBarActionMode(f);
                }
                ga9 ga9Var = profileActivity.z0;
                if (ga9Var != null) {
                    ga9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int i2 = -1;
                if (profileActivity.I6 != null) {
                    u0 = -1;
                } else {
                    u0 = j6c.u0(j6c.ei, profileActivity.D0);
                }
                int i3 = j6c.xj;
                int u05 = j6c.u0(i3, profileActivity.D0);
                int T0 = cm.T0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.I6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(cm.T0(f, 1.0f, j6c.u0(j6c.b8, profileActivity.D0), u05));
                }
                if (profileActivity.I6 != null) {
                    u02 = -1;
                } else {
                    u02 = j6c.u0(j6c.p8, profileActivity.D0);
                }
                int u06 = j6c.u0(j6c.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.J(cm.T0(f, 1.0f, u02, u06), false);
                uo7 uo7Var = profileActivity.I6;
                if (uo7Var != null) {
                    u03 = 1090519039;
                } else if (uo7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = j6c.u0(j6c.Z7, profileActivity.D0);
                }
                int u07 = j6c.u0(j6c.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.I(cm.T0(f, 1.0f, u03, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    uo7 uo7Var2 = profileActivity.I6;
                    if (uo7Var2 != null) {
                        int g = uo7Var2.g();
                        boolean o = profileActivity.I6.o(j6c.I.o());
                        uo7 uo7Var3 = profileActivity.I6;
                        if (o) {
                            i = uo7Var3.k();
                        } else {
                            i = uo7Var3.i();
                        }
                        int f3 = lq2.f(0.4f, g, i);
                        if (j6c.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = j6c.a(0.1f, f2, f3);
                    } else {
                        u04 = j6c.u0(j6c.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(cm.T0(f, 1.0f, u04, j6c.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    if (profileActivity.I6 == null) {
                        i2 = j6c.u0(j6c.ji, profileActivity.D0);
                    }
                    profileActivity.L.setColorFilter(cm.T0(f, 1.0f, i2, j6c.u0(j6c.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(cm.T0(f, 1.0f, j6c.u0(j6c.ii, profileActivity.D0), j6c.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.e4();
                w79 w79Var = profileActivity.s0;
                int i4 = w79.r;
                ProfileActivity profileActivity3 = w79Var.n;
                if (profileActivity3.P0) {
                    g3bVar = profileActivity3.T0;
                } else if (profileActivity3.R0) {
                    g3bVar = profileActivity3.V0;
                } else {
                    g3bVar = profileActivity3.X0;
                    if (g3bVar == null) {
                        g3bVar = null;
                    }
                }
                if (g3bVar != null) {
                    if (profileActivity.Q0 || profileActivity.R0 || profileActivity.P0) {
                        profileActivity.h3(0, profileActivity.Q1(), true);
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
                return Float.valueOf(profileActivity.q6);
        }
    }
}
