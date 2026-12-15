package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hz8 extends so {
    public final byte b;
    public final ProfileActivity c;

    public hz8(ProfileActivity profileActivity, byte b) {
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
        j45 j45Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        fva fvaVar;
        int u04;
        int i;
        float f2;
        int G1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.b1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.n6 > 0.0f) {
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
                profileActivity.n6 = f;
                j45Var = ((e) profileActivity).glassEngine;
                j45Var.g();
                if (z3) {
                    profileActivity.N1();
                }
                profileActivity.d4();
                profileActivity.e4();
                fz8 fz8Var = profileActivity.r;
                if (fz8Var != null && !profileActivity.q2) {
                    Object tag = fz8Var.getTag();
                    if (tag instanceof Integer) {
                        G1 = profileActivity.G1(vxb.u0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        G1 = profileActivity.G1(vxb.u0(vxb.v8, profileActivity.A0), Boolean.TRUE);
                    }
                    fz8Var.setTextColor(hp2.f(f, G1, vxb.u0(vxb.yj, profileActivity.A0)));
                }
                profileActivity.g4();
                gz8 gz8Var = profileActivity.v0;
                if (gz8Var != null) {
                    gz8Var.setActionBarActionMode(f);
                }
                i39 i39Var = profileActivity.w0;
                if (i39Var != null) {
                    i39Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.F6 != null) {
                    u0 = -1;
                } else {
                    u0 = vxb.u0(vxb.ei, profileActivity.A0);
                }
                int i3 = vxb.xj;
                int u05 = vxb.u0(i3, profileActivity.A0);
                int T0 = bm.T0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.F6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(bm.T0(f, 1.0f, vxb.u0(vxb.b8, profileActivity.A0), u05));
                }
                if (profileActivity.F6 != null) {
                    u02 = -1;
                } else {
                    u02 = vxb.u0(vxb.p8, profileActivity.A0);
                }
                int u06 = vxb.u0(vxb.s8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(bm.T0(f, 1.0f, u02, u06), false);
                xi7 xi7Var = profileActivity.F6;
                if (xi7Var != null) {
                    u03 = 1090519039;
                } else if (xi7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = vxb.u0(vxb.Z7, profileActivity.A0);
                }
                int u07 = vxb.u0(vxb.t8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(bm.T0(f, 1.0f, u03, u07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    xi7 xi7Var2 = profileActivity.F6;
                    if (xi7Var2 != null) {
                        int g = xi7Var2.g();
                        boolean o = profileActivity.F6.o(vxb.I.o());
                        xi7 xi7Var3 = profileActivity.F6;
                        if (o) {
                            i = xi7Var3.k();
                        } else {
                            i = xi7Var3.i();
                        }
                        int f3 = hp2.f(0.4f, g, i);
                        if (vxb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = vxb.a(0.1f, f2, f3);
                    } else {
                        u04 = vxb.u0(vxb.ii, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.T0(f, 1.0f, u04, vxb.u0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.F6 == null) {
                        i2 = vxb.u0(vxb.ji, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(bm.T0(f, 1.0f, i2, vxb.u0(vxb.X5, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.T0(f, 1.0f, vxb.u0(vxb.ii, profileActivity.A0), vxb.u0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.X3();
                y09 y09Var = profileActivity.p0;
                int i4 = y09.r;
                ProfileActivity profileActivity3 = y09Var.n;
                if (profileActivity3.M0) {
                    fvaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    fvaVar = profileActivity3.S0;
                } else {
                    fvaVar = profileActivity3.U0;
                    if (fvaVar == null) {
                        fvaVar = null;
                    }
                }
                if (fvaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.a3(0, profileActivity.J1(), true);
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
                return Float.valueOf(profileActivity.b1);
            default:
                a aVar = (a) obj;
                return Float.valueOf(profileActivity.n6);
        }
    }
}
