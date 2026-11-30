package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cu8 extends rn {
    public final byte b;
    public final ProfileActivity c;

    public cu8(ProfileActivity profileActivity, byte b) {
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
        n05 n05Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        kpa kpaVar;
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
                n05Var = ((e) profileActivity).glassEngine;
                n05Var.g();
                if (z3) {
                    profileActivity.G1();
                }
                profileActivity.R3();
                profileActivity.S3();
                yt8 yt8Var = profileActivity.r;
                if (yt8Var != null && !profileActivity.q2) {
                    Object tag = yt8Var.getTag();
                    if (tag instanceof Integer) {
                        z1 = profileActivity.z1(xrb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        z1 = profileActivity.z1(xrb.v0(xrb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    yt8Var.setTextColor(fn2.f(f, z1, xrb.v0(xrb.Gj, profileActivity.A0)));
                }
                profileActivity.U3();
                zt8 zt8Var = profileActivity.v0;
                if (zt8Var != null) {
                    zt8Var.setActionBarActionMode(f);
                }
                vx8 vx8Var = profileActivity.w0;
                if (vx8Var != null) {
                    vx8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = xrb.v0(xrb.mi, profileActivity.A0);
                }
                int i3 = xrb.Fj;
                int v05 = xrb.v0(i3, profileActivity.A0);
                int S0 = hl.S0(f, 1.0f, v0, v05);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(hl.S0(f, 1.0f, xrb.v0(xrb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = xrb.v0(xrb.v8, profileActivity.A0);
                }
                int v06 = xrb.v0(xrb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.H(hl.S0(f, 1.0f, v02, v06), false);
                ue7 ue7Var = profileActivity.n6;
                if (ue7Var != null) {
                    v03 = 1090519039;
                } else if (ue7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = xrb.v0(xrb.f8, profileActivity.A0);
                }
                int v07 = xrb.v0(xrb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.G(hl.S0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ue7 ue7Var2 = profileActivity.n6;
                    if (ue7Var2 != null) {
                        int g = ue7Var2.g();
                        boolean o = profileActivity.n6.o(xrb.I.o());
                        ue7 ue7Var3 = profileActivity.n6;
                        if (o) {
                            i = ue7Var3.k();
                        } else {
                            i = ue7Var3.i();
                        }
                        int f3 = fn2.f(0.4f, g, i);
                        if (xrb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = xrb.a(0.1f, f2, f3);
                    } else {
                        v04 = xrb.v0(xrb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(hl.S0(f, 1.0f, v04, xrb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.n6 == null) {
                        i2 = xrb.v0(xrb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(hl.S0(f, 1.0f, i2, xrb.v0(xrb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(hl.S0(f, 1.0f, xrb.v0(xrb.qi, profileActivity.A0), xrb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.L3();
                nv8 nv8Var = profileActivity.p0;
                int i4 = nv8.r;
                ProfileActivity profileActivity3 = nv8Var.n;
                if (profileActivity3.M0) {
                    kpaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    kpaVar = profileActivity3.S0;
                } else {
                    kpaVar = profileActivity3.U0;
                    if (kpaVar == null) {
                        kpaVar = null;
                    }
                }
                if (kpaVar != null) {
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
