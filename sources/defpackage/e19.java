package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class e19 extends so {
    public final byte b;
    public final ProfileActivity c;

    public e19(ProfileActivity profileActivity, byte b) {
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
        x45 x45Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        kxa kxaVar;
        int u04;
        int i;
        float f2;
        int F1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.b1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.a6 > 0.0f) {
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
                profileActivity.a6 = f;
                x45Var = ((e) profileActivity).glassEngine;
                x45Var.g();
                if (z3) {
                    profileActivity.M1();
                }
                profileActivity.f4();
                profileActivity.g4();
                b19 b19Var = profileActivity.r;
                if (b19Var != null && !profileActivity.q2) {
                    Object tag = b19Var.getTag();
                    if (tag instanceof Integer) {
                        F1 = profileActivity.F1(p0c.u0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        F1 = profileActivity.F1(p0c.u0(p0c.v8, profileActivity.A0), Boolean.TRUE);
                    }
                    b19Var.setTextColor(fp2.f(f, F1, p0c.u0(p0c.yj, profileActivity.A0)));
                }
                profileActivity.i4();
                c19 c19Var = profileActivity.v0;
                if (c19Var != null) {
                    c19Var.setActionBarActionMode(f);
                }
                e59 e59Var = profileActivity.w0;
                if (e59Var != null) {
                    e59Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.t6 != null) {
                    u0 = -1;
                } else {
                    u0 = p0c.u0(p0c.ei, profileActivity.A0);
                }
                int i3 = p0c.xj;
                int u05 = p0c.u0(i3, profileActivity.A0);
                int U0 = bm.U0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.t6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(bm.U0(f, 1.0f, p0c.u0(p0c.b8, profileActivity.A0), u05));
                }
                if (profileActivity.t6 != null) {
                    u02 = -1;
                } else {
                    u02 = p0c.u0(p0c.p8, profileActivity.A0);
                }
                int u06 = p0c.u0(p0c.s8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.K(bm.U0(f, 1.0f, u02, u06), false);
                fk7 fk7Var = profileActivity.t6;
                if (fk7Var != null) {
                    u03 = 1090519039;
                } else if (fk7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = p0c.u0(p0c.Z7, profileActivity.A0);
                }
                int u07 = p0c.u0(p0c.t8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.J(bm.U0(f, 1.0f, u03, u07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    fk7 fk7Var2 = profileActivity.t6;
                    if (fk7Var2 != null) {
                        int g = fk7Var2.g();
                        boolean o = profileActivity.t6.o(p0c.I.o());
                        fk7 fk7Var3 = profileActivity.t6;
                        if (o) {
                            i = fk7Var3.k();
                        } else {
                            i = fk7Var3.i();
                        }
                        int f3 = fp2.f(0.4f, g, i);
                        if (p0c.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = p0c.a(0.1f, f2, f3);
                    } else {
                        u04 = p0c.u0(p0c.ii, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.U0(f, 1.0f, u04, p0c.u0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.t6 == null) {
                        i2 = p0c.u0(p0c.ji, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(bm.U0(f, 1.0f, i2, p0c.u0(p0c.X5, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.U0(f, 1.0f, p0c.u0(p0c.ii, profileActivity.A0), p0c.u0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.Z3();
                q29 q29Var = profileActivity.p0;
                int i4 = q29.r;
                ProfileActivity profileActivity3 = q29Var.n;
                if (profileActivity3.M0) {
                    kxaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    kxaVar = profileActivity3.S0;
                } else {
                    kxaVar = profileActivity3.U0;
                    if (kxaVar == null) {
                        kxaVar = null;
                    }
                }
                if (kxaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.c3(0, profileActivity.I1(), true);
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
                return Float.valueOf(profileActivity.a6);
        }
    }
}
