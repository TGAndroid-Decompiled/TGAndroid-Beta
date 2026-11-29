package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dt8 extends so {
    public final byte b;
    public final ProfileActivity c;

    public dt8(ProfileActivity profileActivity, byte b) {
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
        o05 o05Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        moa moaVar;
        int v04;
        int i;
        float f2;
        int B1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.b1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.b6 > 0.0f) {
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
                profileActivity.b6 = f;
                o05Var = ((e) profileActivity).glassEngine;
                o05Var.g();
                if (z3) {
                    profileActivity.I1();
                }
                profileActivity.V3();
                profileActivity.W3();
                zs8 zs8Var = profileActivity.r;
                if (zs8Var != null && !profileActivity.q2) {
                    Object tag = zs8Var.getTag();
                    if (tag instanceof Integer) {
                        B1 = profileActivity.B1(brb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        B1 = profileActivity.B1(brb.v0(brb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    zs8Var.setTextColor(co2.f(f, B1, brb.v0(brb.Gj, profileActivity.A0)));
                }
                profileActivity.Y3();
                at8 at8Var = profileActivity.v0;
                if (at8Var != null) {
                    at8Var.setActionBarActionMode(f);
                }
                ww8 ww8Var = profileActivity.w0;
                if (ww8Var != null) {
                    ww8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.s6 != null) {
                    v0 = -1;
                } else {
                    v0 = brb.v0(brb.mi, profileActivity.A0);
                }
                int i3 = brb.Fj;
                int v05 = brb.v0(i3, profileActivity.A0);
                int R0 = hm.R0(f, 1.0f, v0, v05);
                profileActivity.f.setTextColor(R0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.s6 != null) {
                        R0 = -1;
                    }
                    drawable.setColorFilter(R0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(hm.R0(f, 1.0f, brb.v0(brb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.s6 != null) {
                    v02 = -1;
                } else {
                    v02 = brb.v0(brb.v8, profileActivity.A0);
                }
                int v06 = brb.v0(brb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.I(hm.R0(f, 1.0f, v02, v06), false);
                oe7 oe7Var = profileActivity.s6;
                if (oe7Var != null) {
                    v03 = 1090519039;
                } else if (oe7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = brb.v0(brb.f8, profileActivity.A0);
                }
                int v07 = brb.v0(brb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.H(hm.R0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    oe7 oe7Var2 = profileActivity.s6;
                    if (oe7Var2 != null) {
                        int g = oe7Var2.g();
                        boolean o = profileActivity.s6.o(brb.I.o());
                        oe7 oe7Var3 = profileActivity.s6;
                        if (o) {
                            i = oe7Var3.k();
                        } else {
                            i = oe7Var3.i();
                        }
                        int f3 = co2.f(0.4f, g, i);
                        if (brb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = brb.a(0.1f, f2, f3);
                    } else {
                        v04 = brb.v0(brb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(hm.R0(f, 1.0f, v04, brb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.s6 == null) {
                        i2 = brb.v0(brb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(hm.R0(f, 1.0f, i2, brb.v0(brb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(hm.R0(f, 1.0f, brb.v0(brb.qi, profileActivity.A0), brb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.P3();
                nu8 nu8Var = profileActivity.p0;
                int i4 = nu8.r;
                ProfileActivity profileActivity3 = nu8Var.n;
                if (profileActivity3.M0) {
                    moaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    moaVar = profileActivity3.S0;
                } else {
                    moaVar = profileActivity3.U0;
                    if (moaVar == null) {
                        moaVar = null;
                    }
                }
                if (moaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.R2(0, profileActivity.E1(), true);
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
                return Float.valueOf(profileActivity.b6);
        }
    }
}
