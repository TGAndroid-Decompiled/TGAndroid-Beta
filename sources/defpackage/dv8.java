package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dv8 extends qn {
    public final byte b;
    public final ProfileActivity c;

    public dv8(ProfileActivity profileActivity, byte b) {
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
        j15 j15Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        oqa oqaVar;
        int v04;
        int i;
        float f2;
        int z1;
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
                j15Var = ((e) profileActivity).glassEngine;
                j15Var.g();
                if (z3) {
                    profileActivity.G1();
                }
                profileActivity.R3();
                profileActivity.S3();
                zu8 zu8Var = profileActivity.r;
                if (zu8Var != null && !profileActivity.q2) {
                    Object tag = zu8Var.getTag();
                    if (tag instanceof Integer) {
                        z1 = profileActivity.z1(zsb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        z1 = profileActivity.z1(zsb.v0(zsb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    zu8Var.setTextColor(yn2.f(f, z1, zsb.v0(zsb.Gj, profileActivity.A0)));
                }
                profileActivity.U3();
                av8 av8Var = profileActivity.v0;
                if (av8Var != null) {
                    av8Var.setActionBarActionMode(f);
                }
                vy8 vy8Var = profileActivity.w0;
                if (vy8Var != null) {
                    vy8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = zsb.v0(zsb.mi, profileActivity.A0);
                }
                int i3 = zsb.Fj;
                int v05 = zsb.v0(i3, profileActivity.A0);
                int S0 = gl.S0(f, 1.0f, v0, v05);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(gl.S0(f, 1.0f, zsb.v0(zsb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = zsb.v0(zsb.v8, profileActivity.A0);
                }
                int v06 = zsb.v0(zsb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(gl.S0(f, 1.0f, v02, v06), false);
                vf7 vf7Var = profileActivity.n6;
                if (vf7Var != null) {
                    v03 = 1090519039;
                } else if (vf7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = zsb.v0(zsb.f8, profileActivity.A0);
                }
                int v07 = zsb.v0(zsb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(gl.S0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    vf7 vf7Var2 = profileActivity.n6;
                    if (vf7Var2 != null) {
                        int g = vf7Var2.g();
                        boolean o = profileActivity.n6.o(zsb.I.o());
                        vf7 vf7Var3 = profileActivity.n6;
                        if (o) {
                            i = vf7Var3.k();
                        } else {
                            i = vf7Var3.i();
                        }
                        int f3 = yn2.f(0.4f, g, i);
                        if (zsb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = zsb.a(0.1f, f2, f3);
                    } else {
                        v04 = zsb.v0(zsb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(gl.S0(f, 1.0f, v04, zsb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.n6 == null) {
                        i2 = zsb.v0(zsb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(gl.S0(f, 1.0f, i2, zsb.v0(zsb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(gl.S0(f, 1.0f, zsb.v0(zsb.qi, profileActivity.A0), zsb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.L3();
                nw8 nw8Var = profileActivity.p0;
                int i4 = nw8.r;
                ProfileActivity profileActivity3 = nw8Var.n;
                if (profileActivity3.M0) {
                    oqaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    oqaVar = profileActivity3.S0;
                } else {
                    oqaVar = profileActivity3.U0;
                    if (oqaVar == null) {
                        oqaVar = null;
                    }
                }
                if (oqaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.O2(0, profileActivity.C1(), true);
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
