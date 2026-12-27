package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class s79 extends rp {
    public final byte b;
    public final ProfileActivity c;

    public s79(ProfileActivity profileActivity, byte b) {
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
        ea5 ea5Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        u4b u4bVar;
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
                ea5Var = ((e) profileActivity).glassEngine;
                ea5Var.g();
                if (z3) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                p79 p79Var = profileActivity.r;
                if (p79Var != null && !profileActivity.t2) {
                    Object tag = p79Var.getTag();
                    if (tag instanceof Integer) {
                        N1 = profileActivity.N1(ord.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0]));
                    } else {
                        N1 = profileActivity.N1(ord.u0(ord.v8, profileActivity.D0), Boolean.TRUE);
                    }
                    p79Var.setTextColor(gr2.f(f, N1, ord.u0(ord.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                q79 q79Var = profileActivity.y0;
                if (q79Var != null) {
                    q79Var.setActionBarActionMode(f);
                }
                rb9 rb9Var = profileActivity.z0;
                if (rb9Var != null) {
                    rb9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int i2 = -1;
                if (profileActivity.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = ord.u0(ord.ei, profileActivity.D0);
                }
                int i3 = ord.xj;
                int u05 = ord.u0(i3, profileActivity.D0);
                int U0 = an.U0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(an.U0(f, 1.0f, ord.u0(ord.b8, profileActivity.D0), u05));
                }
                if (profileActivity.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = ord.u0(ord.p8, profileActivity.D0);
                }
                int u06 = ord.u0(ord.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(an.U0(f, 1.0f, u02, u06), false);
                aq7 aq7Var = profileActivity.B6;
                if (aq7Var != null) {
                    u03 = 1090519039;
                } else if (aq7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = ord.u0(ord.Z7, profileActivity.D0);
                }
                int u07 = ord.u0(ord.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(an.U0(f, 1.0f, u03, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    aq7 aq7Var2 = profileActivity.B6;
                    if (aq7Var2 != null) {
                        int g = aq7Var2.g();
                        boolean o = profileActivity.B6.o(ord.I.o());
                        aq7 aq7Var3 = profileActivity.B6;
                        if (o) {
                            i = aq7Var3.k();
                        } else {
                            i = aq7Var3.i();
                        }
                        int f3 = gr2.f(0.4f, g, i);
                        if (ord.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = ord.a(0.1f, f2, f3);
                    } else {
                        u04 = ord.u0(ord.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(an.U0(f, 1.0f, u04, ord.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    if (profileActivity.B6 == null) {
                        i2 = ord.u0(ord.ji, profileActivity.D0);
                    }
                    profileActivity.L.setColorFilter(an.U0(f, 1.0f, i2, ord.u0(ord.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(an.U0(f, 1.0f, ord.u0(ord.ii, profileActivity.D0), ord.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                e99 e99Var = profileActivity.s0;
                int i4 = e99.r;
                ProfileActivity profileActivity3 = e99Var.n;
                if (profileActivity3.P0) {
                    u4bVar = profileActivity3.T0;
                } else if (profileActivity3.R0) {
                    u4bVar = profileActivity3.V0;
                } else {
                    u4bVar = profileActivity3.X0;
                    if (u4bVar == null) {
                        u4bVar = null;
                    }
                }
                if (u4bVar != null) {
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
