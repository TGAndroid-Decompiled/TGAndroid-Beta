package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cz8 extends ep {
    public final byte b;
    public final ProfileActivity c;

    public cz8(ProfileActivity profileActivity, byte b) {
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
        c65 c65Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        tta ttaVar;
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
                c65Var = ((e) profileActivity).glassEngine;
                c65Var.g();
                if (z3) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                zy8 zy8Var = profileActivity.r;
                if (zy8Var != null && !profileActivity.t2) {
                    Object tag = zy8Var.getTag();
                    if (tag instanceof Integer) {
                        N1 = profileActivity.N1(aje.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0]));
                    } else {
                        N1 = profileActivity.N1(aje.u0(aje.v8, profileActivity.D0), Boolean.TRUE);
                    }
                    zy8Var.setTextColor(ro2.f(f, N1, aje.u0(aje.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                az8 az8Var = profileActivity.y0;
                if (az8Var != null) {
                    az8Var.setActionBarActionMode(f);
                }
                w29 w29Var = profileActivity.z0;
                if (w29Var != null) {
                    w29Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int i2 = -1;
                if (profileActivity.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = aje.u0(aje.ei, profileActivity.D0);
                }
                int i3 = aje.xj;
                int u05 = aje.u0(i3, profileActivity.D0);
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
                    profileActivity.O.b(nm.U0(f, 1.0f, aje.u0(aje.b8, profileActivity.D0), u05));
                }
                if (profileActivity.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = aje.u0(aje.p8, profileActivity.D0);
                }
                int u06 = aje.u0(aje.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.M(nm.U0(f, 1.0f, u02, u06), false);
                xi7 xi7Var = profileActivity.B6;
                if (xi7Var != null) {
                    u03 = 1090519039;
                } else if (xi7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = aje.u0(aje.Z7, profileActivity.D0);
                }
                int u07 = aje.u0(aje.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.L(nm.U0(f, 1.0f, u03, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    xi7 xi7Var2 = profileActivity.B6;
                    if (xi7Var2 != null) {
                        int g = xi7Var2.g();
                        boolean o = profileActivity.B6.o(aje.I.o());
                        xi7 xi7Var3 = profileActivity.B6;
                        if (o) {
                            i = xi7Var3.k();
                        } else {
                            i = xi7Var3.i();
                        }
                        int f3 = ro2.f(0.4f, g, i);
                        if (aje.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = aje.a(0.1f, f2, f3);
                    } else {
                        u04 = aje.u0(aje.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(nm.U0(f, 1.0f, u04, aje.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    if (profileActivity.B6 == null) {
                        i2 = aje.u0(aje.ji, profileActivity.D0);
                    }
                    profileActivity.L.setColorFilter(nm.U0(f, 1.0f, i2, aje.u0(aje.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(nm.U0(f, 1.0f, aje.u0(aje.ii, profileActivity.D0), aje.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                k09 k09Var = profileActivity.s0;
                int i4 = k09.r;
                ProfileActivity profileActivity3 = k09Var.n;
                if (profileActivity3.P0) {
                    ttaVar = profileActivity3.T0;
                } else if (profileActivity3.R0) {
                    ttaVar = profileActivity3.V0;
                } else {
                    ttaVar = profileActivity3.X0;
                    if (ttaVar == null) {
                        ttaVar = null;
                    }
                }
                if (ttaVar != null) {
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
