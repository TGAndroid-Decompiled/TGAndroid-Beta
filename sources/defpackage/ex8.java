package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ex8 extends fo {
    public final byte b;
    public final ProfileActivity c;

    public ex8(ProfileActivity profileActivity, byte b) {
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
        n25 n25Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        usa usaVar;
        int v04;
        int i;
        float f2;
        int A1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.b1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.W5 > 0.0f) {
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
                profileActivity.W5 = f;
                n25Var = ((e) profileActivity).glassEngine;
                n25Var.g();
                if (z3) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                ax8 ax8Var = profileActivity.r;
                if (ax8Var != null && !profileActivity.q2) {
                    Object tag = ax8Var.getTag();
                    if (tag instanceof Integer) {
                        A1 = profileActivity.A1(lvb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        A1 = profileActivity.A1(lvb.v0(lvb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    ax8Var.setTextColor(mo2.f(f, A1, lvb.v0(lvb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                bx8 bx8Var = profileActivity.v0;
                if (bx8Var != null) {
                    bx8Var.setActionBarActionMode(f);
                }
                y09 y09Var = profileActivity.w0;
                if (y09Var != null) {
                    y09Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = lvb.v0(lvb.mi, profileActivity.A0);
                }
                int i3 = lvb.Fj;
                int v05 = lvb.v0(i3, profileActivity.A0);
                int S0 = pl.S0(f, 1.0f, v0, v05);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(pl.S0(f, 1.0f, lvb.v0(lvb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = lvb.v0(lvb.v8, profileActivity.A0);
                }
                int v06 = lvb.v0(lvb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(pl.S0(f, 1.0f, v02, v06), false);
                ah7 ah7Var = profileActivity.n6;
                if (ah7Var != null) {
                    v03 = 1090519039;
                } else if (ah7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = lvb.v0(lvb.f8, profileActivity.A0);
                }
                int v07 = lvb.v0(lvb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(pl.S0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ah7 ah7Var2 = profileActivity.n6;
                    if (ah7Var2 != null) {
                        int g = ah7Var2.g();
                        boolean o = profileActivity.n6.o(lvb.I.o());
                        ah7 ah7Var3 = profileActivity.n6;
                        if (o) {
                            i = ah7Var3.k();
                        } else {
                            i = ah7Var3.i();
                        }
                        int f3 = mo2.f(0.4f, g, i);
                        if (lvb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = lvb.a(0.1f, f2, f3);
                    } else {
                        v04 = lvb.v0(lvb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(pl.S0(f, 1.0f, v04, lvb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.n6 == null) {
                        i2 = lvb.v0(lvb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(pl.S0(f, 1.0f, i2, lvb.v0(lvb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(pl.S0(f, 1.0f, lvb.v0(lvb.qi, profileActivity.A0), lvb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.M3();
                oy8 oy8Var = profileActivity.p0;
                int i4 = oy8.r;
                ProfileActivity profileActivity3 = oy8Var.n;
                if (profileActivity3.M0) {
                    usaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    usaVar = profileActivity3.S0;
                } else {
                    usaVar = profileActivity3.U0;
                    if (usaVar == null) {
                        usaVar = null;
                    }
                }
                if (usaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.P2(0, profileActivity.D1(), true);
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
                return Float.valueOf(profileActivity.W5);
        }
    }
}
