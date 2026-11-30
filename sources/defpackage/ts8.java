package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ts8 extends qn {
    public final byte b;
    public final ProfileActivity c;

    public ts8(ProfileActivity profileActivity, byte b) {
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
        sz4 sz4Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        doa doaVar;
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
                sz4Var = ((e) profileActivity).glassEngine;
                sz4Var.g();
                if (z3) {
                    profileActivity.G1();
                }
                profileActivity.R3();
                profileActivity.S3();
                ps8 ps8Var = profileActivity.r;
                if (ps8Var != null && !profileActivity.q2) {
                    Object tag = ps8Var.getTag();
                    if (tag instanceof Integer) {
                        z1 = profileActivity.z1(pqb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        z1 = profileActivity.z1(pqb.v0(pqb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    ps8Var.setTextColor(en2.f(f, z1, pqb.v0(pqb.Gj, profileActivity.A0)));
                }
                profileActivity.U3();
                qs8 qs8Var = profileActivity.v0;
                if (qs8Var != null) {
                    qs8Var.setActionBarActionMode(f);
                }
                mw8 mw8Var = profileActivity.w0;
                if (mw8Var != null) {
                    mw8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = pqb.v0(pqb.mi, profileActivity.A0);
                }
                int i3 = pqb.Fj;
                int v05 = pqb.v0(i3, profileActivity.A0);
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
                    profileActivity.L.b(gl.S0(f, 1.0f, pqb.v0(pqb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = pqb.v0(pqb.v8, profileActivity.A0);
                }
                int v06 = pqb.v0(pqb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.H(gl.S0(f, 1.0f, v02, v06), false);
                sd7 sd7Var = profileActivity.n6;
                if (sd7Var != null) {
                    v03 = 1090519039;
                } else if (sd7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = pqb.v0(pqb.f8, profileActivity.A0);
                }
                int v07 = pqb.v0(pqb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.G(gl.S0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    sd7 sd7Var2 = profileActivity.n6;
                    if (sd7Var2 != null) {
                        int g = sd7Var2.g();
                        boolean o = profileActivity.n6.o(pqb.I.o());
                        sd7 sd7Var3 = profileActivity.n6;
                        if (o) {
                            i = sd7Var3.k();
                        } else {
                            i = sd7Var3.i();
                        }
                        int f3 = en2.f(0.4f, g, i);
                        if (pqb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = pqb.a(0.1f, f2, f3);
                    } else {
                        v04 = pqb.v0(pqb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(gl.S0(f, 1.0f, v04, pqb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.n6 == null) {
                        i2 = pqb.v0(pqb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(gl.S0(f, 1.0f, i2, pqb.v0(pqb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(gl.S0(f, 1.0f, pqb.v0(pqb.qi, profileActivity.A0), pqb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.L3();
                eu8 eu8Var = profileActivity.p0;
                int i4 = eu8.r;
                ProfileActivity profileActivity3 = eu8Var.n;
                if (profileActivity3.M0) {
                    doaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    doaVar = profileActivity3.S0;
                } else {
                    doaVar = profileActivity3.U0;
                    if (doaVar == null) {
                        doaVar = null;
                    }
                }
                if (doaVar != null) {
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
